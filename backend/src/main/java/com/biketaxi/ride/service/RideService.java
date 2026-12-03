package com.biketaxi.ride.service;
import com.biketaxi.ride.dto.*;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.repository.RideRepository;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.repository.CaptainRepository;
import com.biketaxi.dispatch.service.DispatchService;
import com.biketaxi.fare.dto.FareEstimateRequest;
import com.biketaxi.fare.service.FareService;
import com.biketaxi.ledger.service.LedgerService;
import com.biketaxi.rider.repository.RiderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.security.SecureRandom;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RideService {
 private final RideRepository rides;
 private final RiderRepository riders;
 private final CaptainRepository captains;
 private final FareService fares;
 private final DispatchService dispatch;
 private final LedgerService ledger;
 private final SecureRandom secureRandom = new SecureRandom();

 public RideService(RideRepository rides, RiderRepository riders, CaptainRepository captains,
                    FareService fares, DispatchService dispatch, LedgerService ledger){
  this.rides=rides;this.riders=riders;this.captains=captains;
  this.fares=fares;this.dispatch=dispatch;this.ledger=ledger;
 }

 @Transactional
 public Ride create(CreateRideRequest req){
  if(!riders.existsById(req.riderId())) throw new NoSuchElementException("Rider not found");
  Ride r=new Ride(); r.setRiderId(req.riderId()); r.setPickup(req.pickup().trim());
  r.setDestination(req.destination()); r.setDistanceKm(req.distanceKm());
  r.setEstimatedFare(fares.estimate(new FareEstimateRequest(
   req.pickup(),req.destination(),req.distanceKm())).estimatedFare());
  r.setOtp(String.format("%04d",secureRandom.nextInt(10_000)));
  Ride saved=rides.save(r);
  captains.findByApprovalStatusAndAvailable("APPROVED",true)
   .forEach(captain->dispatch.createOffer(saved.getId(),captain.getId()));
  return saved;
 }
 @Transactional
 public Ride accept(Long id, AcceptRideRequest req){
  Ride r=rides.findByIdForUpdate(id).orElseThrow(()->new NoSuchElementException("Ride not found"));
  if(!"REQUESTED".equals(r.getStatus())) throw new IllegalStateException("Ride is no longer available");
  Captain captain=captains.findByIdForUpdate(req.captainId())
   .orElseThrow(()->new NoSuchElementException("Captain not found"));
  if(!"APPROVED".equals(captain.getApprovalStatus()) || !captain.isAvailable())
   throw new IllegalStateException("Captain must be approved and online to accept rides");
  captain.setAvailable(false);
  r.setCaptainId(captain.getId());
  r.setStatus("ACCEPTED");
  dispatch.closeRideOffers(id,"EXPIRED");
  return r;
 }
 @Transactional
 public Ride start(Long id, OtpRequest req){
  Ride r=rides.findByIdForUpdate(id).orElseThrow(()->new NoSuchElementException("Ride not found"));
  if(!"ACCEPTED".equals(r.getStatus())) throw new IllegalStateException("Ride must be accepted first");
  if(!req.otp().equals(r.getOtp())) throw new IllegalArgumentException("Invalid OTP");
  r.setStatus("ONGOING"); r.setStartedAt(LocalDateTime.now()); return r;
 }
 @Transactional
 public Ride complete(Long id){
  Ride r=rides.findByIdForUpdate(id).orElseThrow(()->new NoSuchElementException("Ride not found"));
  if(!"ONGOING".equals(r.getStatus())) throw new IllegalStateException("Only ongoing rides can be completed");
  r.setStatus("COMPLETED"); r.setCompletedAt(LocalDateTime.now());
  r.setFinalFare(r.getEstimatedFare());
  Captain captain=captains.findByIdForUpdate(r.getCaptainId())
   .orElseThrow(()->new NoSuchElementException("Captain not found"));
  captain.setAvailable(true);
  ledger.settleOnce(r.getId(),captain.getId(),r.getFinalFare());
  return r;
 }
 @Transactional(readOnly=true)
 public Ride get(Long id){return rides.findById(id).orElseThrow(()->new NoSuchElementException("Ride not found"));}
 @Transactional(readOnly=true)
 public List<Ride> forRider(Long riderId){
  if(!riders.existsById(riderId)) throw new NoSuchElementException("Rider not found");
  return rides.findByRiderIdOrderByCreatedAtDesc(riderId);
 }
 @Transactional(readOnly=true)
 public List<Ride> forCaptain(Long captainId){
  if(!captains.existsById(captainId)) throw new NoSuchElementException("Captain not found");
  return rides.findByCaptainIdOrderByCreatedAtDesc(captainId);
 }
 @Transactional(readOnly=true)
 public List<Ride> pendingRequests(){
  return rides.findByStatusOrderByCreatedAtDesc("REQUESTED");
 }
 @Transactional(readOnly=true)
 public List<Ride> allRides(){
  return rides.findAll();
 }
}

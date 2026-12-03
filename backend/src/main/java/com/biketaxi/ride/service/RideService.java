package com.biketaxi.ride.service;
import com.biketaxi.ride.dto.*;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.repository.RideRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RideService {
 private final RideRepository rides;
 public RideService(RideRepository rides){this.rides=rides;}

 public Ride create(CreateRideRequest req){
  Ride r=new Ride(); r.setRiderId(req.riderId()); r.setPickup(req.pickup());
  r.setDestination(req.destination()); r.setDistanceKm(req.distanceKm());
  r.setEstimatedFare(BigDecimal.valueOf(50)); r.setOtp(String.valueOf((int)(1000+Math.random()*9000)));
  return rides.save(r);
 }
 @Transactional
 public Ride accept(Long id, AcceptRideRequest req){
  Ride r=rides.findById(id).orElseThrow();
  if(!"REQUESTED".equals(r.getStatus())) throw new IllegalStateException("Ride is no longer available");
  r.setCaptainId(req.captainId()); r.setStatus("ACCEPTED"); return r;
 }
 @Transactional
 public Ride start(Long id, OtpRequest req){
  Ride r=rides.findById(id).orElseThrow();
  if(!"ACCEPTED".equals(r.getStatus())) throw new IllegalStateException("Ride must be accepted first");
  if(!req.otp().equals(r.getOtp())) throw new IllegalArgumentException("Invalid OTP");
  r.setStatus("ONGOING"); r.setStartedAt(LocalDateTime.now()); return r;
 }
 @Transactional
 public Ride complete(Long id){
  Ride r=rides.findById(id).orElseThrow();
  if(!"ONGOING".equals(r.getStatus())) throw new IllegalStateException("Only ongoing rides can be completed");
  r.setStatus("COMPLETED"); r.setCompletedAt(LocalDateTime.now());
  r.setFinalFare(r.getEstimatedFare()); return r;
 }
 public Ride get(Long id){return rides.findById(id).orElseThrow();}
}

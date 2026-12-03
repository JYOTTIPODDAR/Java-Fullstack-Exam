package com.biketaxi.dispatch.service;
import com.biketaxi.dispatch.entity.DispatchOffer;
import com.biketaxi.dispatch.repository.DispatchOfferRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class DispatchService {
 private final DispatchOfferRepository offers;
 public DispatchService(DispatchOfferRepository offers){this.offers=offers;}
 public DispatchOffer createOffer(Long rideId,Long captainId){
  DispatchOffer o=new DispatchOffer();o.setRideId(rideId);o.setCaptainId(captainId);
  o.setExpiresAt(LocalDateTime.now().plusSeconds(30));return offers.save(o);
 }
 public List<DispatchOffer> activeOffers(Long captainId){
  return offers.findByCaptainIdAndStatusAndExpiresAtAfterOrderByCreatedAtDesc(
   captainId,"OFFERED",LocalDateTime.now());
 }
 public void closeRideOffers(Long rideId,String status){
  offers.findByRideIdAndStatus(rideId,"OFFERED").forEach(offer->{
   offer.setStatus(status);
   offers.save(offer);
  });
 }
}

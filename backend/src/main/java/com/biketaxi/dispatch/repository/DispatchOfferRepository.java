package com.biketaxi.dispatch.repository;
import com.biketaxi.dispatch.entity.DispatchOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDateTime;
public interface DispatchOfferRepository extends JpaRepository<DispatchOffer,Long>{
 List<DispatchOffer> findByRideId(Long rideId);
 List<DispatchOffer> findByCaptainIdAndStatusAndExpiresAtAfterOrderByCreatedAtDesc(
  Long captainId,String status,LocalDateTime now);
 List<DispatchOffer> findByRideIdAndStatus(Long rideId,String status);
}

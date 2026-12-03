package com.biketaxi.dispatch.repository;
import com.biketaxi.dispatch.entity.DispatchOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DispatchOfferRepository extends JpaRepository<DispatchOffer,Long>{
 List<DispatchOffer> findByRideId(Long rideId);
}

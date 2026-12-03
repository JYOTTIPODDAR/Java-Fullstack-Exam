package com.biketaxi.ride.repository;
import com.biketaxi.ride.entity.Ride;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from Ride r where r.id = :id")
    java.util.Optional<Ride> findByIdForUpdate(@Param("id") Long id);
    List<Ride> findByRiderIdOrderByCreatedAtDesc(Long riderId);
    List<Ride> findByCaptainIdOrderByCreatedAtDesc(Long captainId);
    List<Ride> findByStatusOrderByCreatedAtDesc(String status);
    long countByStatus(String status);
}

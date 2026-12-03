package com.biketaxi.ride.repository;
import com.biketaxi.ride.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RideRepository extends JpaRepository<Ride, Long> {}

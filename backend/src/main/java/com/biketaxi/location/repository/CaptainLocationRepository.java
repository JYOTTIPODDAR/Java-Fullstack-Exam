package com.biketaxi.location.repository;
import com.biketaxi.location.entity.CaptainLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CaptainLocationRepository extends JpaRepository<CaptainLocation,Long>{Optional<CaptainLocation> findByCaptainId(Long captainId);}

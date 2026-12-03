package com.biketaxi.location.service;
import com.biketaxi.location.dto.LocationUpdateRequest;
import com.biketaxi.location.entity.CaptainLocation;
import com.biketaxi.location.repository.CaptainLocationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
@Service
public class LocationService {
 private final CaptainLocationRepository repo;
 public LocationService(CaptainLocationRepository repo){this.repo=repo;}
 public CaptainLocation update(Long captainId,LocationUpdateRequest req){
  CaptainLocation loc=repo.findByCaptainId(captainId).orElseGet(CaptainLocation::new);
  loc.setCaptainId(captainId);loc.setLatitude(req.latitude());loc.setLongitude(req.longitude());
  loc.setUpdatedAt(LocalDateTime.now());return repo.save(loc);
 }
}

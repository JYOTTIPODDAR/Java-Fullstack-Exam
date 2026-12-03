package com.biketaxi.location.service;
import com.biketaxi.location.dto.LocationUpdateRequest;
import com.biketaxi.location.entity.CaptainLocation;
import com.biketaxi.location.repository.CaptainLocationRepository;
import com.biketaxi.captain.repository.CaptainRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;
@Service
public class LocationService {
 private final CaptainLocationRepository repo;
 private final CaptainRepository captains;
 public LocationService(CaptainLocationRepository repo,CaptainRepository captains){this.repo=repo;this.captains=captains;}
 public CaptainLocation update(Long captainId,LocationUpdateRequest req){
  if(!captains.existsById(captainId)) throw new NoSuchElementException("Captain not found");
  CaptainLocation loc=repo.findByCaptainId(captainId).orElseGet(CaptainLocation::new);
  loc.setCaptainId(captainId);loc.setLatitude(req.latitude());loc.setLongitude(req.longitude());
  loc.setUpdatedAt(LocalDateTime.now());return repo.save(loc);
 }
}

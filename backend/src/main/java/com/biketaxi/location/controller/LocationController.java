package com.biketaxi.location.controller;
import com.biketaxi.location.dto.LocationUpdateRequest;
import com.biketaxi.location.entity.CaptainLocation;
import com.biketaxi.location.service.LocationService;
import com.biketaxi.location.repository.CaptainLocationRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.NoSuchElementException;
@RestController @RequestMapping("/api/captains")
public class LocationController {
 private final LocationService service;
 private final CaptainLocationRepository locations;
 public LocationController(LocationService service,CaptainLocationRepository locations){this.service=service;this.locations=locations;}
 @PutMapping("/{id}/location") public CaptainLocation update(@PathVariable Long id,@Valid @RequestBody LocationUpdateRequest req){return service.update(id,req);}
 @GetMapping("/{id}/location") public CaptainLocation get(@PathVariable Long id){
  return locations.findByCaptainId(id).orElseThrow(()->new NoSuchElementException("Captain location not found"));
 }
}

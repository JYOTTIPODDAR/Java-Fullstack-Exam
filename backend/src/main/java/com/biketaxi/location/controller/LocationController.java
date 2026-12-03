package com.biketaxi.location.controller;
import com.biketaxi.location.dto.LocationUpdateRequest;
import com.biketaxi.location.entity.CaptainLocation;
import com.biketaxi.location.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/captains")
public class LocationController {
 private final LocationService service;
 public LocationController(LocationService service){this.service=service;}
 @PutMapping("/{id}/location") public CaptainLocation update(@PathVariable Long id,@Valid @RequestBody LocationUpdateRequest req){return service.update(id,req);}
}

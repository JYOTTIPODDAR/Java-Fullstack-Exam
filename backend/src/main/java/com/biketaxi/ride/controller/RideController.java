package com.biketaxi.ride.controller;
import com.biketaxi.ride.dto.*;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/rides")
public class RideController {
 private final RideService service;
 public RideController(RideService service){this.service=service;}
 @PostMapping public Ride create(@Valid @RequestBody CreateRideRequest req){return service.create(req);}
 @GetMapping("/{id}") public Ride get(@PathVariable Long id){return service.get(id);}
 @GetMapping public List<Ride> requests(){return service.pendingRequests();}
 @PostMapping("/{id}/accept") public Ride accept(@PathVariable Long id,@Valid @RequestBody AcceptRideRequest req){return service.accept(id,req);}
 @PostMapping("/{id}/start") public Ride start(@PathVariable Long id,@Valid @RequestBody OtpRequest req){return service.start(id,req);}
 @PostMapping("/{id}/complete") public Ride complete(@PathVariable Long id){return service.complete(id);}
}

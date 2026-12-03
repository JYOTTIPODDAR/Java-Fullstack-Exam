package com.biketaxi.rider.controller;
import com.biketaxi.rider.dto.RiderRegistrationRequest;
import com.biketaxi.rider.entity.Rider;
import com.biketaxi.rider.service.RiderService;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/riders")
public class RiderController {
 private final RiderService service;
 private final RideService rides;
 public RiderController(RiderService service,RideService rides){this.service=service;this.rides=rides;}
 @PostMapping("/register") public Rider register(@Valid @RequestBody RiderRegistrationRequest req){return service.register(req);}
 @GetMapping("/{id}") public Rider get(@PathVariable Long id){return service.get(id);}
 @GetMapping("/{id}/rides") public List<Ride> rides(@PathVariable Long id){return rides.forRider(id);}
}

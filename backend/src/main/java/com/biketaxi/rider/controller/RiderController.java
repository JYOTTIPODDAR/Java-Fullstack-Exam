package com.biketaxi.rider.controller;
import com.biketaxi.rider.dto.RiderRegistrationRequest;
import com.biketaxi.rider.entity.Rider;
import com.biketaxi.rider.service.RiderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/riders")
public class RiderController {
 private final RiderService service;
 public RiderController(RiderService service){this.service=service;}
 @PostMapping("/register") public Rider register(@Valid @RequestBody RiderRegistrationRequest req){return service.register(req);}
 @GetMapping("/{id}") public Rider get(@PathVariable Long id){return service.get(id);}
}

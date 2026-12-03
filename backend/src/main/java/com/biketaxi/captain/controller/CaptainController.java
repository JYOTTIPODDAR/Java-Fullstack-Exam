package com.biketaxi.captain.controller;
import com.biketaxi.captain.dto.CaptainRegistrationRequest;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.service.CaptainService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/captains")
public class CaptainController {
 private final CaptainService service;
 public CaptainController(CaptainService service){this.service=service;}
 @PostMapping("/register") public Captain register(@Valid @RequestBody CaptainRegistrationRequest req){return service.register(req);}
 @GetMapping("/{id}") public Captain get(@PathVariable Long id){return service.get(id);}
 @PutMapping("/{id}/availability") public Captain availability(@PathVariable Long id,@RequestParam boolean available){return service.availability(id,available);}
}

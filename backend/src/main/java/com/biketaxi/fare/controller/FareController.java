package com.biketaxi.fare.controller;
import com.biketaxi.fare.dto.*;
import com.biketaxi.fare.service.FareService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/fares")
public class FareController {
 private final FareService service;
 public FareController(FareService service){this.service=service;}
 @PostMapping("/estimate") public FareEstimateResponse estimate(@Valid @RequestBody FareEstimateRequest req){return service.estimate(req);}
}

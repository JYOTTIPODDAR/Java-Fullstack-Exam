package com.biketaxi.captain.controller;
import com.biketaxi.captain.dto.CaptainRegistrationRequest;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.service.CaptainService;
import com.biketaxi.dispatch.entity.DispatchOffer;
import com.biketaxi.dispatch.service.DispatchService;
import com.biketaxi.ledger.entity.LedgerEntry;
import com.biketaxi.ledger.service.LedgerService;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
@RestController @RequestMapping("/api/captains")
public class CaptainController {
 private final CaptainService service;
 private final DispatchService dispatch;
 private final RideService rides;
 private final LedgerService ledger;
 public CaptainController(CaptainService service,DispatchService dispatch,RideService rides,LedgerService ledger){
  this.service=service;this.dispatch=dispatch;this.rides=rides;this.ledger=ledger;
 }
 @PostMapping("/register") public Captain register(@Valid @RequestBody CaptainRegistrationRequest req){return service.register(req);}
 @GetMapping("/{id}") public Captain get(@PathVariable Long id){return service.get(id);}
 @PutMapping("/{id}/availability") public Captain availability(@PathVariable Long id,@RequestParam boolean available){return service.availability(id,available);}
 @GetMapping("/available") public List<Captain> available(){return service.availableCaptains();}
 @GetMapping("/{id}/offers") public List<DispatchOffer> offers(@PathVariable Long id){return dispatch.activeOffers(id);}
 @GetMapping("/{id}/rides") public List<Ride> rides(@PathVariable Long id){return rides.forCaptain(id);}
 @GetMapping("/{id}/earnings") public CaptainEarnings earnings(@PathVariable Long id){
  return new CaptainEarnings(ledger.totalForCaptain(id),ledger.forCaptain(id));
 }
 public record CaptainEarnings(BigDecimal total,List<LedgerEntry> entries){}
}

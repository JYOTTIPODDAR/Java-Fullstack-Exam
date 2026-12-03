package com.biketaxi.rider.service;
import com.biketaxi.rider.dto.RiderRegistrationRequest;
import com.biketaxi.rider.entity.Rider;
import com.biketaxi.rider.repository.RiderRepository;
import org.springframework.stereotype.Service;
import java.util.Locale;
import java.util.NoSuchElementException;
@Service
public class RiderService {
 private final RiderRepository repo;
 public RiderService(RiderRepository repo){this.repo=repo;}
 public Rider register(RiderRegistrationRequest req){
  String email=req.email().trim().toLowerCase(Locale.ROOT);
  if(repo.findByEmail(email).isPresent()) throw new IllegalArgumentException("Email already registered");
  Rider r=new Rider();r.setFullName(req.fullName().trim());r.setEmail(email);r.setPhone(req.phone());return repo.save(r);
 }
 public Rider get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Rider not found"));}
}

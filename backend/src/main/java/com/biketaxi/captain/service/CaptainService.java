package com.biketaxi.captain.service;
import com.biketaxi.captain.dto.CaptainRegistrationRequest;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.repository.CaptainRepository;
import org.springframework.stereotype.Service;
@Service
public class CaptainService {
 private final CaptainRepository repo;
 public CaptainService(CaptainRepository repo){this.repo=repo;}
 public Captain register(CaptainRegistrationRequest req){
  if(repo.findByEmail(req.email()).isPresent()) throw new IllegalArgumentException("Email already registered");
  Captain c=new Captain();c.setFullName(req.fullName());c.setEmail(req.email());c.setPhone(req.phone());
  c.setVehicleNumber(req.vehicleNumber());c.setLicenseNumber(req.licenseNumber());return repo.save(c);
 }
 public Captain get(Long id){return repo.findById(id).orElseThrow();}
 public Captain availability(Long id,boolean value){Captain c=get(id);if(!"APPROVED".equals(c.getApprovalStatus()))throw new IllegalStateException("Captain is not approved");c.setAvailable(value);return repo.save(c);}
}

package com.biketaxi.captain.service;
import com.biketaxi.captain.dto.CaptainRegistrationRequest;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.repository.CaptainRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
@Service
public class CaptainService {
 private final CaptainRepository repo;
 public CaptainService(CaptainRepository repo){this.repo=repo;}
 public Captain register(CaptainRegistrationRequest req){
  String email=req.email().trim().toLowerCase(Locale.ROOT);
  if(repo.findByEmail(email).isPresent()) throw new IllegalArgumentException("Email already registered");
  Captain c=new Captain();c.setFullName(req.fullName().trim());c.setEmail(email);c.setPhone(req.phone());
  c.setVehicleNumber(req.vehicleNumber());c.setLicenseNumber(req.licenseNumber());return repo.save(c);
 }
 public Captain get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Captain not found"));}
 public Captain availability(Long id,boolean value){Captain c=get(id);if(!"APPROVED".equals(c.getApprovalStatus()))throw new IllegalStateException("Captain is not approved");c.setAvailable(value);return repo.save(c);}
 public List<Captain> availableCaptains(){return repo.findByApprovalStatusAndAvailable("APPROVED",true);}
}

package com.biketaxi.admin.controller;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.repository.CaptainRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;
@RestController @RequestMapping("/api/admin/captains")
public class AdminCaptainController {
 private final CaptainRepository repo;
 public AdminCaptainController(CaptainRepository repo){this.repo=repo;}
 @GetMapping("/pending") public List<Captain> pending(){return repo.findByApprovalStatus("PENDING");}
 @GetMapping public List<Captain> all(){return repo.findAll();}
 @PutMapping("/{id}/approve") public Captain approve(@PathVariable Long id){
  Captain c=repo.findById(id).orElseThrow(()->new NoSuchElementException("Captain not found"));
  if(!"PENDING".equals(c.getApprovalStatus())) throw new IllegalStateException("Only pending captains can be approved");
  c.setApprovalStatus("APPROVED");return repo.save(c);
 }
 @PutMapping("/{id}/reject") public Captain reject(@PathVariable Long id){
  Captain c=repo.findById(id).orElseThrow(()->new NoSuchElementException("Captain not found"));
  if(!"PENDING".equals(c.getApprovalStatus())) throw new IllegalStateException("Only pending captains can be rejected");
  c.setApprovalStatus("REJECTED");c.setAvailable(false);return repo.save(c);
 }
}

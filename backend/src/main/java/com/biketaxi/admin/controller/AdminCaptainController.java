package com.biketaxi.admin.controller;
import com.biketaxi.captain.entity.Captain;
import com.biketaxi.captain.repository.CaptainRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/admin/captains")
public class AdminCaptainController {
 private final CaptainRepository repo;
 public AdminCaptainController(CaptainRepository repo){this.repo=repo;}
 @GetMapping("/pending") public List<Captain> pending(){return repo.findByApprovalStatus("PENDING");}
 @PutMapping("/{id}/approve") public Captain approve(@PathVariable Long id){Captain c=repo.findById(id).orElseThrow();c.setApprovalStatus("APPROVED");return repo.save(c);}
 @PutMapping("/{id}/reject") public Captain reject(@PathVariable Long id){Captain c=repo.findById(id).orElseThrow();c.setApprovalStatus("REJECTED");c.setAvailable(false);return repo.save(c);}
}

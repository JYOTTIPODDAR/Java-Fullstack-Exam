package com.biketaxi.ledger.service;
import com.biketaxi.ledger.entity.LedgerEntry;
import com.biketaxi.ledger.repository.LedgerEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service
public class LedgerService {
 private final LedgerEntryRepository repo;
 public LedgerService(LedgerEntryRepository repo){this.repo=repo;}
 @Transactional
 public LedgerEntry settleOnce(Long rideId,Long captainId,BigDecimal amount){
  return repo.findByRideIdAndEntryType(rideId,"CAPTAIN_CREDIT").orElseGet(()->{
   LedgerEntry e=new LedgerEntry();e.setRideId(rideId);e.setUserId(captainId);
   e.setEntryType("CAPTAIN_CREDIT");e.setAmount(amount);return repo.save(e);
  });
 }
 public List<LedgerEntry> forCaptain(Long captainId){
  return repo.findByUserIdOrderByCreatedAtDesc(captainId);
 }
 public BigDecimal totalForCaptain(Long captainId){
  BigDecimal total=repo.totalForUser(captainId);
  return total == null ? BigDecimal.ZERO : total;
 }
 public List<LedgerEntry> allEntries(){
  return repo.findAll();
 }
}

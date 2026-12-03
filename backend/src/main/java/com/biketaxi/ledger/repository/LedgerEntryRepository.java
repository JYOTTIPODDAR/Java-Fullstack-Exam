package com.biketaxi.ledger.repository;
import com.biketaxi.ledger.entity.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface LedgerEntryRepository extends JpaRepository<LedgerEntry,Long>{
 Optional<LedgerEntry> findByRideIdAndEntryType(Long rideId,String entryType);
}

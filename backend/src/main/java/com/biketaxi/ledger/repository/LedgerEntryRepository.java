package com.biketaxi.ledger.repository;
import com.biketaxi.ledger.entity.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface LedgerEntryRepository extends JpaRepository<LedgerEntry,Long>{
 Optional<LedgerEntry> findByRideIdAndEntryType(Long rideId,String entryType);
 List<LedgerEntry> findByUserIdOrderByCreatedAtDesc(Long userId);
 @Query("select coalesce(sum(e.amount), 0) from LedgerEntry e where e.userId = :userId")
 BigDecimal totalForUser(@Param("userId") Long userId);
}

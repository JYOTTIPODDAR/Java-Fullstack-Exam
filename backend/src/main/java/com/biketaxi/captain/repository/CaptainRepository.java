package com.biketaxi.captain.repository;
import com.biketaxi.captain.entity.Captain;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface CaptainRepository extends JpaRepository<Captain,Long>{
 Optional<Captain> findByEmail(String email);
 List<Captain> findByApprovalStatus(String approvalStatus);
 List<Captain> findByApprovalStatusAndAvailable(String approvalStatus,boolean available);
 long countByApprovalStatus(String approvalStatus);
 long countByApprovalStatusAndAvailable(String approvalStatus,boolean available);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select c from Captain c where c.id = :id")
 Optional<Captain> findByIdForUpdate(@Param("id") Long id);
}

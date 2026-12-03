package com.biketaxi.captain.repository;
import com.biketaxi.captain.entity.Captain;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CaptainRepository extends JpaRepository<Captain,Long>{
 Optional<Captain> findByEmail(String email);
 List<Captain> findByApprovalStatus(String approvalStatus);
 List<Captain> findByApprovalStatusAndAvailable(String approvalStatus,boolean available);
}

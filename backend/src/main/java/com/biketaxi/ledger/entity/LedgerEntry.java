package com.biketaxi.ledger.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="ledger_entries", uniqueConstraints=@UniqueConstraint(columnNames={"rideId","entryType"}))
public class LedgerEntry {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long rideId; private Long userId; private String entryType;
 private BigDecimal amount; private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getRideId(){return rideId;} public void setRideId(Long v){rideId=v;}
 public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
 public String getEntryType(){return entryType;} public void setEntryType(String v){entryType=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
}

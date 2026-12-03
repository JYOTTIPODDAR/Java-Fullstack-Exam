package com.biketaxi.dispatch.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="dispatch_offers")
public class DispatchOffer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long rideId; private Long captainId; private String status="OFFERED";
 private LocalDateTime expiresAt; private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getRideId(){return rideId;} public void setRideId(Long v){rideId=v;}
 public Long getCaptainId(){return captainId;} public void setCaptainId(Long v){captainId=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getExpiresAt(){return expiresAt;} public void setExpiresAt(LocalDateTime v){expiresAt=v;}
}

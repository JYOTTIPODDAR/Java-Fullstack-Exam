package com.biketaxi.ride.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "rides")
public class Ride {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 private Long riderId; private Long captainId;
 @Column(nullable=false) private String pickup;
 @Column(nullable=false) private String destination;
 private Double distanceKm;
 private BigDecimal estimatedFare;
 private BigDecimal finalFare;
 @Column(nullable=false) private String status = "REQUESTED";
 private String otp;
 private LocalDateTime createdAt = LocalDateTime.now();
 private LocalDateTime startedAt; private LocalDateTime completedAt;
 public Long getId(){return id;} public Long getRiderId(){return riderId;} public void setRiderId(Long v){riderId=v;}
 public Long getCaptainId(){return captainId;} public void setCaptainId(Long v){captainId=v;}
 public String getPickup(){return pickup;} public void setPickup(String v){pickup=v;}
 public String getDestination(){return destination;} public void setDestination(String v){destination=v;}
 public Double getDistanceKm(){return distanceKm;} public void setDistanceKm(Double v){distanceKm=v;}
 public BigDecimal getEstimatedFare(){return estimatedFare;} public void setEstimatedFare(BigDecimal v){estimatedFare=v;}
 public BigDecimal getFinalFare(){return finalFare;} public void setFinalFare(BigDecimal v){finalFare=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getOtp(){return otp;} public void setOtp(String v){otp=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getStartedAt(){return startedAt;} public void setStartedAt(LocalDateTime v){startedAt=v;}
 public LocalDateTime getCompletedAt(){return completedAt;} public void setCompletedAt(LocalDateTime v){completedAt=v;}
}

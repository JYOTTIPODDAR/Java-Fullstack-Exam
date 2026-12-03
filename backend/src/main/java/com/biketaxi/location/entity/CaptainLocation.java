package com.biketaxi.location.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="captain_locations")
public class CaptainLocation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private Long captainId;
 private double latitude; private double longitude;
 private LocalDateTime updatedAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getCaptainId(){return captainId;} public void setCaptainId(Long v){captainId=v;}
 public double getLatitude(){return latitude;} public void setLatitude(double v){latitude=v;}
 public double getLongitude(){return longitude;} public void setLongitude(double v){longitude=v;}
 public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime v){updatedAt=v;}
}

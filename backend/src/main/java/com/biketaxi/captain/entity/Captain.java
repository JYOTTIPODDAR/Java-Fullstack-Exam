package com.biketaxi.captain.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="captains")
public class Captain {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String fullName;
 @Column(nullable=false,unique=true) private String email;
 private String phone; private String vehicleNumber; private String licenseNumber;
 private String approvalStatus="PENDING"; private boolean available=false;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getVehicleNumber(){return vehicleNumber;} public void setVehicleNumber(String v){vehicleNumber=v;}
 public String getLicenseNumber(){return licenseNumber;} public void setLicenseNumber(String v){licenseNumber=v;}
 public String getApprovalStatus(){return approvalStatus;} public void setApprovalStatus(String v){approvalStatus=v;}
 public boolean isAvailable(){return available;} public void setAvailable(boolean v){available=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}

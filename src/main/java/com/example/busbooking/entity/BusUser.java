package com.example.busbooking.entity;
import jakarta.persistence.*;
@Entity @Table(name="bus_users") public class BusUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=120) private String email;
 @Column(nullable=false,length=100) private String fullName;
 @Column(nullable=false,length=120) private String passwordHash;
 public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;} public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
}

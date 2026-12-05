package com.edushield.model;

import jakarta.persistence.*;

@Entity @Table(name="students")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(name="roll_number",nullable=false,unique=true) private String rollNumber;
    @Column(nullable=false,unique=true) private String email;
    private String phone;
    private String department;
    private String year;
    private String status="ACTIVE";
    @OneToOne @JoinColumn(name="user_id",unique=true) private User user;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getRollNumber(){return rollNumber;} public void setRollNumber(String rollNumber){this.rollNumber=rollNumber;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
    public String getDepartment(){return department;} public void setDepartment(String department){this.department=department;}
    public String getYear(){return year;} public void setYear(String year){this.year=year;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public User getUser(){return user;} public void setUser(User user){this.user=user;}
}

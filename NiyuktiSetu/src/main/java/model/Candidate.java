package com.example.niyuktisetu.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidates")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String rfid;
    private String rollNumber;

    private LocalDateTime interviewStartTime;
    private LocalDateTime interviewEndTime;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRfid() { return rfid; }
    public void setRfid(String rfid) { this.rfid = rfid; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public LocalDateTime getInterviewStartTime() { return interviewStartTime; }
    public void setInterviewStartTime(LocalDateTime interviewStartTime) { this.interviewStartTime = interviewStartTime; }

    public LocalDateTime getInterviewEndTime() { return interviewEndTime; }
    public void setInterviewEndTime(LocalDateTime interviewEndTime) { this.interviewEndTime = interviewEndTime; }
}

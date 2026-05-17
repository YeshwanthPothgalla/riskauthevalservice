package com.yeshwanth.riskauthdemo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "login_history")
public class LoginHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "username_attempted", nullable = false)
    private String usernameAttempted;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "device_id")
    private String deviceId;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "failure_reason")
    private String failureReason;

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "challenge_required")
    private Boolean challengeRequired;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getUsernameAttempted() { return usernameAttempted; }
    public String getIpAddress() { return ipAddress; }
    public String getDeviceId() { return deviceId; }
    public String getStatus() { return status; }
    public String getFailureReason() { return failureReason; }
    public Integer getRiskScore() { return riskScore; }
    public Boolean getChallengeRequired() { return challengeRequired; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setUsernameAttempted(String usernameAttempted) { this.usernameAttempted = usernameAttempted; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public void setStatus(String status) { this.status = status; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public void setRiskScore(Integer riskScore) { this.riskScore = riskScore; }
    public void setChallengeRequired(Boolean challengeRequired) { this.challengeRequired = challengeRequired; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
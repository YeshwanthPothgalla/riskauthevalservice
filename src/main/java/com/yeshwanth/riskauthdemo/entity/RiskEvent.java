package com.yeshwanth.riskauthdemo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "risk_events")
public class RiskEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "login_history_id")
    private Long loginHistoryId;

    @Column(name = "risk_type", nullable = false)
    private String riskType;

    @Column(name = "risk_score", nullable = false)
    private Integer riskScore;

    @Column(name = "reason")
    private String reason;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "device_id")
    private String deviceId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getLoginHistoryId() { return loginHistoryId; }
    public String getRiskType() { return riskType; }
    public Integer getRiskScore() { return riskScore; }
    public String getReason() { return reason; }
    public String getIpAddress() { return ipAddress; }
    public String getDeviceId() { return deviceId; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setLoginHistoryId(Long loginHistoryId) { this.loginHistoryId = loginHistoryId; }
    public void setRiskType(String riskType) { this.riskType = riskType; }
    public void setRiskScore(Integer riskScore) { this.riskScore = riskScore; }
    public void setReason(String reason) { this.reason = reason; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
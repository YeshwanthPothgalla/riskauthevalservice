package com.yeshwanth.riskauthdemo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auth_challenges")
public class AuthChallenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "login_history_id", nullable = false)
    private Long loginHistoryId;

    @Column(name = "challenge_type", nullable = false)
    private String challengeType;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "otp_code")
    private String otpCode;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getLoginHistoryId() { return loginHistoryId; }
    public String getChallengeType() { return challengeType; }
    public String getStatus() { return status; }
    public String getOtpCode() { return otpCode; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setLoginHistoryId(Long loginHistoryId) { this.loginHistoryId = loginHistoryId; }
    public void setChallengeType(String challengeType) { this.challengeType = challengeType; }
    public void setStatus(String status) { this.status = status; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
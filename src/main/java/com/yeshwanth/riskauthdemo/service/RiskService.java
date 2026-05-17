package com.yeshwanth.riskauthdemo.service;

import com.yeshwanth.riskauthdemo.entity.UserDevice;
import org.springframework.stereotype.Service;

@Service
public class RiskService {

    public int calculateRiskScore(UserDevice userDevice, String ipAddress, String deviceId) {
        int score = 0;

        if (userDevice == null) {
            score += 70;
        } else {
            if (Boolean.FALSE.equals(userDevice.getIsTrusted())) {
                score += 40;
            }
            if (Boolean.TRUE.equals(userDevice.getIsBlocked())) {
                score += 100;
            }
        }

        if (ipAddress != null && ipAddress.startsWith("10.")) {
            score += 20;
        }

        if (deviceId != null && deviceId.toLowerCase().contains("unknown")) {
            score += 20;
        }

        return score;
    }

    public boolean isChallengeRequired(int riskScore) {
        return riskScore >= 50 && riskScore < 100;
    }

    public boolean isBlocked(int riskScore) {
        return riskScore >= 100;
    }
}
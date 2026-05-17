package com.yeshwanth.riskauthdemo.service;

import com.yeshwanth.riskauthdemo.entity.*;
import com.yeshwanth.riskauthdemo.generated.model.LoginRequest;
import com.yeshwanth.riskauthdemo.generated.model.LoginResponse;
import com.yeshwanth.riskauthdemo.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class LoginService {

    private final UserRepository userRepository;
    private final UserDeviceRepository userDeviceRepository;
    private final LoginHistoryRepository loginHistoryRepository;
    private final RiskEventRepository riskEventRepository;
    private final AuthChallengeRepository authChallengeRepository;
    private final RiskService riskService;

    public LoginService(UserRepository userRepository,
                        UserDeviceRepository userDeviceRepository,
                        LoginHistoryRepository loginHistoryRepository,
                        RiskEventRepository riskEventRepository,
                        AuthChallengeRepository authChallengeRepository,
                        RiskService riskService) {
        this.userRepository = userRepository;
        this.userDeviceRepository = userDeviceRepository;
        this.loginHistoryRepository = loginHistoryRepository;
        this.riskEventRepository = riskEventRepository;
        this.authChallengeRepository = authChallengeRepository;
        this.riskService = riskService;
    }

    public LoginResponse login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());

        if (userOpt.isEmpty()) {
            saveFailedLogin(request, null, "USER_NOT_FOUND");
            return new LoginResponse()
                    .status(LoginResponse.StatusEnum.FAIL)
                    .message("User not found");
        }

        User user = userOpt.get();

        if (!user.getPassword().equals(request.getPassword())) {
            saveFailedLogin(request, user.getId(), "INVALID_PASSWORD");
            return new LoginResponse()
                    .status(LoginResponse.StatusEnum.FAIL)
                    .message("Invalid password");
        }

        Optional<UserDevice> userDeviceOpt =
                userDeviceRepository.findByUserIdAndDeviceId(user.getId(), request.getDeviceId());

        UserDevice userDevice = userDeviceOpt.orElse(null);

        int riskScore = riskService.calculateRiskScore(userDevice, request.getIpAddress(), request.getDeviceId());

        LoginHistory loginHistory = new LoginHistory();
        loginHistory.setUserId(user.getId());
        loginHistory.setUsernameAttempted(request.getUsername());
        loginHistory.setIpAddress(request.getIpAddress());
        loginHistory.setDeviceId(request.getDeviceId());
        loginHistory.setRiskScore(riskScore);
        loginHistory.setCreatedAt(LocalDateTime.now());

        if (riskService.isBlocked(riskScore)) {
            loginHistory.setStatus("FAIL");
            loginHistory.setFailureReason("BLOCKED_RISK");
            loginHistory.setChallengeRequired(false);
            loginHistoryRepository.save(loginHistory);

            saveRiskEvent(user.getId(), loginHistory.getId(), "BLOCKED_RISK", riskScore,
                    "Risk score too high", request.getIpAddress(), request.getDeviceId());

            return new LoginResponse()
                    .status(LoginResponse.StatusEnum.FAIL)
                    .message("Login blocked due to high risk");
        }

        if (riskService.isChallengeRequired(riskScore)) {
            loginHistory.setStatus("CHALLENGE");
            loginHistory.setFailureReason("ADDITIONAL_VERIFICATION_REQUIRED");
            loginHistory.setChallengeRequired(true);
            loginHistoryRepository.save(loginHistory);

            saveRiskEvent(user.getId(), loginHistory.getId(), "CHALLENGE_REQUIRED", riskScore,
                    "Additional verification required", request.getIpAddress(), request.getDeviceId());

            saveChallenge(user.getId(), loginHistory.getId());

            return new LoginResponse()
                    .status(LoginResponse.StatusEnum.CHALLENGE)
                    .message("Additional verification required");
        }

        loginHistory.setStatus("SUCCESS");
        loginHistory.setFailureReason(null);
        loginHistory.setChallengeRequired(false);
        loginHistoryRepository.save(loginHistory);

        upsertDevice(user, userDevice, request.getDeviceId());

        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        return new LoginResponse()
                .status(LoginResponse.StatusEnum.SUCCESS)
                .message("Login successful");
    }

    private void saveFailedLogin(LoginRequest request, Long userId, String reason) {
        LoginHistory loginHistory = new LoginHistory();
        loginHistory.setUserId(userId);
        loginHistory.setUsernameAttempted(request.getUsername());
        loginHistory.setIpAddress(request.getIpAddress());
        loginHistory.setDeviceId(request.getDeviceId());
        loginHistory.setStatus("FAIL");
        loginHistory.setFailureReason(reason);
        loginHistory.setRiskScore(0);
        loginHistory.setChallengeRequired(false);
        loginHistory.setCreatedAt(LocalDateTime.now());

        loginHistoryRepository.save(loginHistory);
    }

    private void saveRiskEvent(Long userId,
                               Long loginHistoryId,
                               String riskType,
                               int riskScore,
                               String reason,
                               String ipAddress,
                               String deviceId) {
        RiskEvent riskEvent = new RiskEvent();
        riskEvent.setUserId(userId);
        riskEvent.setLoginHistoryId(loginHistoryId);
        riskEvent.setRiskType(riskType);
        riskEvent.setRiskScore(riskScore);
        riskEvent.setReason(reason);
        riskEvent.setIpAddress(ipAddress);
        riskEvent.setDeviceId(deviceId);
        riskEvent.setCreatedAt(LocalDateTime.now());

        riskEventRepository.save(riskEvent);
    }

    private void saveChallenge(Long userId, Long loginHistoryId) {
        AuthChallenge challenge = new AuthChallenge();
        challenge.setUserId(userId);
        challenge.setLoginHistoryId(loginHistoryId);
        challenge.setChallengeType("OTP_EMAIL");
        challenge.setStatus("PENDING");
        challenge.setOtpCode(generateOtp());
        challenge.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        challenge.setCreatedAt(LocalDateTime.now());

        authChallengeRepository.save(challenge);
    }

    private void upsertDevice(User user, UserDevice existingDevice, String deviceId) {
        LocalDateTime now = LocalDateTime.now();

        if (existingDevice != null) {
            existingDevice.setLastSeenAt(now);
            existingDevice.setUpdatedAt(now);
            userDeviceRepository.save(existingDevice);
            return;
        }

        UserDevice newDevice = new UserDevice();
        newDevice.setUserId(user.getId());
        newDevice.setDeviceId(deviceId);
        newDevice.setDeviceName("Unknown Device");
        newDevice.setDeviceType("UNKNOWN");
        newDevice.setOs("UNKNOWN");
        newDevice.setBrowser("UNKNOWN");
        newDevice.setIsTrusted(false);
        newDevice.setIsBlocked(false);
        newDevice.setFirstSeenAt(now);
        newDevice.setLastSeenAt(now);
        newDevice.setCreatedAt(now);
        newDevice.setUpdatedAt(now);

        userDeviceRepository.save(newDevice);
    }

    private String generateOtp() {
        return UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
package com.yeshwanth.riskauthdemo.repository;

import com.yeshwanth.riskauthdemo.entity.AuthChallenge;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthChallengeRepository extends JpaRepository<AuthChallenge, Long> {
}
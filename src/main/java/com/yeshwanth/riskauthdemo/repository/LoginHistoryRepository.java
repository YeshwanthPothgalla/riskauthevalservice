package com.yeshwanth.riskauthdemo.repository;

import com.yeshwanth.riskauthdemo.entity.LoginHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long> {
}
package com.yeshwanth.riskauthdemo.repository;

import com.yeshwanth.riskauthdemo.entity.RiskEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskEventRepository extends JpaRepository<RiskEvent, Long> {
}
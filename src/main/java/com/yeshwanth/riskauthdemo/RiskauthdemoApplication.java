package com.yeshwanth.riskauthdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.yeshwanth.riskauthdemo")
@EnableJpaRepositories(basePackages = "com.yeshwanth.riskauthdemo.repository")
public class RiskauthdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RiskauthdemoApplication.class, args);
	}
}
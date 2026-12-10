package com.velocity.insurance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages="com.velocity.insurance.repository")
@EntityScan(basePackages="com.velocity.insurance.entity")
public class IndustrialInsuranceProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(IndustrialInsuranceProjectApplication.class, args);
	}

}

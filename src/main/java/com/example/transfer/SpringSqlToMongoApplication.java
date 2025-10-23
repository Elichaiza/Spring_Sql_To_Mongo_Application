package com.example.transfer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.example.transfer.entity")
public class SpringSqlToMongoApplication {
	public static void main(String[] args) {
		SpringApplication.run(SpringSqlToMongoApplication.class, args);
	}
}

package com.example.QLNH;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.QLNH")
@EnableAutoConfiguration
public class QlnhApplication {

	public static void main(String[] args) {
		SpringApplication.run(QlnhApplication.class, args);
	}

}

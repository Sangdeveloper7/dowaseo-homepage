package com.withhelp.coomooz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class CoomoozProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoomoozProjectApplication.class, args);
	}

}

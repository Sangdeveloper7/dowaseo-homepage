package com.withhelp.coomooz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.http.client.HttpClientAutoConfiguration;
import org.springframework.boot.autoconfigure.web.client.RestClientAutoConfiguration;

@EnableJpaAuditing
@SpringBootApplication(exclude = {SecurityAutoConfiguration.class, HttpClientAutoConfiguration.class, RestClientAutoConfiguration.class})
public class CoomoozProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoomoozProjectApplication.class, args);
	}

}
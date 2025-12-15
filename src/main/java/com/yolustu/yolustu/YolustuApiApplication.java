package com.yolustu.yolustu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class YolustuApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(YolustuApiApplication.class, args);
	}

}

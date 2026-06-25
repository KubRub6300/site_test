package com.wushu.wushu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class WushuApplication {

	public static void main(String[] args) {
		SpringApplication.run(WushuApplication.class, args);
	}

}

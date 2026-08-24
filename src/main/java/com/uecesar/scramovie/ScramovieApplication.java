package com.uecesar.scramovie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.scheduling.annotation.EnableScheduling
public class ScramovieApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScramovieApplication.class, args);
	}

}

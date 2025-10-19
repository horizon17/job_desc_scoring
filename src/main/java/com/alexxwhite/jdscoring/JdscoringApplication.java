package com.alexxwhite.jdscoring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.alexxwhite.jdscoring"})
public class JdscoringApplication {

	public static void main(String[] args) {
		SpringApplication.run(JdscoringApplication.class, args);

	}

}

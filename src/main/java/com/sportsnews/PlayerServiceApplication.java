package com.sportsnews;

import java.time.Instant;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class PlayerServiceApplication {

	private static final Logger logger = LogManager.getLogger(PlayerServiceApplication.class);
	
	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(PlayerServiceApplication.class);
		ConfigurableApplicationContext ctx = app.run(args);
		logger.info("PlayerServiceApplication [{}] has been started at UTC Time [{}]", ctx.getId(),
				Instant.ofEpochMilli(ctx.getStartupDate()));
	}

}

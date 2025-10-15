package com.doterp;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class WebServiceApplication {

	private final static Logger logger = LoggerFactory.getLogger(WebServiceApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(WebServiceApplication.class, args);
		logger.info("Applicação iniciada..." + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
	}

}
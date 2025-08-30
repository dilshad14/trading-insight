package com.trading_insight.app.configuration;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class ApplicationConfig {
	
	@Bean("restTemplate")
	public RestTemplate restTemplate(){		
		RestTemplateBuilder stb = new RestTemplateBuilder();
		return stb.build();
	}

}

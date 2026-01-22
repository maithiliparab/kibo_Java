package com.jsp.rest.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kibocommerce.sdk.common.ApiCredentials;
import com.kibocommerce.sdk.common.KiboConfiguration;

@Configuration
public class Config {
	
	@Bean
	public KiboConfiguration getConfiguration()
	{

		KiboConfiguration config =KiboConfiguration.builder().withTenantId(52667)
				.withSiteId(77849)
				.withCredentials(
		         ApiCredentials.builder().setClientId("1702")
						.setClientSecret("4dde5fe8eb834acca5c7107fea4afdcf").build())
				.withTenantHost("t52667.sandbox.mozu.com")
				.withHomeHost("home.mozu.com")
				.build();

		 return config;
				
		
	}

}

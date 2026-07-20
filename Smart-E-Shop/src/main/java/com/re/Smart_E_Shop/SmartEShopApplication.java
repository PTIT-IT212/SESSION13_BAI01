package com.re.Smart_E_Shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SmartEShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartEShopApplication.class, args);
	}

}

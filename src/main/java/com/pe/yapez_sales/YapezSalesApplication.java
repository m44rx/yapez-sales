package com.pe.yapez_sales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class YapezSalesApplication {

	public static void main(String[] args) {
		SpringApplication.run(YapezSalesApplication.class, args);
	}

}

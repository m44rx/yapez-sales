package com.pe.yapez_sales;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class YapezSalesApplicationTests {

	@Value("${spring.application.name}")
	private String applicationName;

	@Test
	void applicationStartsAndUsesConfiguredName() {
		assertEquals("yapez-sales", applicationName);
	}

}

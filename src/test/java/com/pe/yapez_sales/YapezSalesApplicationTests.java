package com.pe.yapez_sales;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:yapez-sales-test;DB_CLOSE_DELAY=-1",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect",
		"spring.jpa.hibernate.ddl-auto=none"
})
class YapezSalesApplicationTests {

	@Value("${spring.application.name}")
	private String applicationName;

	@Test
	void applicationStartsAndUsesConfiguredName() {
		assertEquals("yapez-sales", applicationName);
	}
}
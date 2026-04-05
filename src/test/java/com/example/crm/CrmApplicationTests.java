package com.example.crm;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.context.annotation.Import;

@Import(TestConfig.class)
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class CrmApplicationTests {

	@Test
	void contextLoads() {
	}

}

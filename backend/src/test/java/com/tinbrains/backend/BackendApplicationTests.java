package com.tinbrains.backend;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@ContextConfiguration(locations = "classpath:/test-context.xml")
class BackendApplicationTests {

	@Test
	void contextLoads() {
	}

}

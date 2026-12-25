package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private HelloController controller;

	// Контролер створено, і він повертає очікуваний текст
	@Test
	void helloReturnsGreeting() {
		assertTrue(controller.sayHello().contains("GitOps"));
	}

	// Застосунок запускається через main (порт 0 означає будь-який вільний)
	@Test
	void applicationStarts() {
		assertDoesNotThrow(() -> DemoApplication.main(new String[] {"--server.port=0"}));
	}

}

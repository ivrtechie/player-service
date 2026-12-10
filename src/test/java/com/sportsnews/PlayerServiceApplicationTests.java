package com.sportsnews;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.hikari.jdbc-url=jdbc:h2:mem:player-service-test",
		"spring.datasource.hikari.driver-class-name=org.h2.Driver",
		"spring.datasource.hikari.username=sa",
		"spring.datasource.hikari.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop"
})
class PlayerServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}

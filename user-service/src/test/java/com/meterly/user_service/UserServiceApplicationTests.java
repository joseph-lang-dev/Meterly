package com.meterly.user_service;

import com.meterly.user_service.entity.User;
import com.meterly.user_service.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class UserServiceApplicationTests {

	private static final int NUMBER_OF_USERS = 10;

	@Autowired
	private UserRepository userRepository;

	@Test
	void contextLoads() {
	}

	@Disabled
	@Test
	void addUsersToDb() {
		for (int i = 1; i < NUMBER_OF_USERS; i++) {
			User user = User.builder()
					.name("User" + i)
					.surname("Surname" + 1)
					.email("user" + i + "@example.com")
					.alerting(i % 2 == 0)
					.energyAlertingThreshold(1000.0 + i)
					.build();
			userRepository.save(user);
		}
		log.info("User Repository populated successfully");
	}

}

package com.sportsnews.initializer;

import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import com.sportsnews.entity.PlayerEntity;
import com.sportsnews.repos.PlayerRepo;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer {

	private static final Logger LOGGER = LogManager.getLogger(DataInitializer.class);
	private final PlayerRepo playerRepo;

	@PostConstruct
	public void initializeData() {
		if (playerRepo.count() > 0) {
			return;
		}

		LOGGER.info("Initializing the database objects!");
		List<PlayerEntity> playerList = Arrays.asList(
				PlayerEntity.builder().firstName("Sachin").middleName("Ramesh").lastName("Tendulkar").country("IND").dateOfBirth("24/04/1974")
				.emailAddr("sachin.tendulkar@ind.com").isDeleted(false)	.build(),
				PlayerEntity.builder().firstName("Rahul").middleName("").lastName("Dravid").country("IND").dateOfBirth("24/04/1973")
				.emailAddr("rahul.dravid@ind.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Sourav").middleName("").lastName("Ganguly").country("IND").dateOfBirth("24/04/1971")
				.emailAddr("sourav.ganguly@ind.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Rohit").middleName("").lastName("Sharma").country("IND").dateOfBirth("24/04/1986")
				.emailAddr("rohit.sharma@ind.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Virat").middleName("").lastName("Kohli").country("IND").dateOfBirth("24/04/1987")
				.emailAddr("virat.kohli@ind.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Brian").middleName("").lastName("Lara").country("WI").dateOfBirth("24/04/1972")
				.emailAddr("brian.lara@wi.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Mark").middleName("").lastName("Waugh").country("AUS").dateOfBirth("24/04/1971")
				.emailAddr("mark.waugh@aus.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Steve").middleName("").lastName("Waugh").country("AUS").dateOfBirth("24/04/1971")
				.emailAddr("steve.waugh@aus.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Kapil").middleName("").lastName("Dev").country("IND").dateOfBirth("24/04/1950")
				.emailAddr("kapil.dev@ind.com").isDeleted(false).build(),
				PlayerEntity.builder().firstName("Nathan").middleName("").lastName("Astle").country("NZ").dateOfBirth("24/04/1971")
				.emailAddr("nathan.astle@nz.com").isDeleted(false).build());

		playerList.stream().forEach(LOGGER::info);
		playerRepo.saveAll(playerList);
	}

}

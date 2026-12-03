package com.sportsnews.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.sportsnews.dto.Player;
import com.sportsnews.entity.PlayerEntity;

@Service
public class PlayerServiceImpl implements PlayerService {

	private static final Logger LOGGER = LogManager.getLogger(PlayerServiceImpl.class);

	@Override
	public List<Player> fetchAllPlayer() {
		return  convertEntityToDto(generatePlayList());
	}


	@Override
	public List<Player> fetchByName(String name) {
		List<Player> playerList = convertEntityToDto(generatePlayList());
		return playerList.stream().filter(searchFilterByName(name)).sorted(Comparator.comparing(Player::getId)).toList();
	}	


	private Predicate<Player> searchFilterByName(String keyword) {
		Predicate<Player> firstNamePredicate = input -> input.getFirstName()!= null &&  input.getFirstName().equalsIgnoreCase(keyword);
		Predicate<Player> lastNamePredicate = input -> input.getLastName()!= null &&  input.getLastName().equalsIgnoreCase(keyword);
		return firstNamePredicate.or(lastNamePredicate);
	}	


	@Override
	public List<Player> fetchByCountry(String country) {
		List<Player> playerList = convertEntityToDto(generatePlayList());
		Predicate<Player> countryPredicate = input -> input.getCountry()!= null &&  input.getCountry().equalsIgnoreCase(country);

		return playerList.stream().filter(countryPredicate).toList();
	}


	private List<PlayerEntity> generatePlayList() {
		return Arrays.asList(new PlayerEntity(1L, "Sachin", "Ramesh", "Tendulkar", "IND", "24/04/1974", "sachin.tendulkar@ind.com"),
				new PlayerEntity(2L, "Rahul", "", "Dravid", "IND", "24/04/1973", "rahul.dravid@ind.com"),
				new PlayerEntity(3L, "Sourav", "", "Ganguly", "IND", "24/04/1972", "sourav.ganguly@ind.com"),
				new PlayerEntity(4L, "Rohit", "", "Sharma", "IND", "5/04/1987", "rohit.sharma@ind.com"),
				new PlayerEntity(5L, "Virat", "", "Kohli", "IND", "17/04/1988", "virat.kohli@ind.com"),
				new PlayerEntity(6L, "Brian", "", "Lara", "WI", "24/04/1972", "brian.lara@wi.com"));
	}


	private List<Player> convertEntityToDto(List<PlayerEntity> playeEntityList) {
		List<Player> playerList = new ArrayList<>();
		playeEntityList.forEach(player-> {
			playerList.add(new Player(player.getId(), player.getFirstName(), player.getMiddleName(), 
					player.getLastName(), player.getCountry(), player.getDateOfBirth(), player.getEmailAddr()));
		});
		return playerList;
	}


	private PlayerEntity convertDtoToEntity(Player player) {
		return new PlayerEntity(player.getId(), player.getFirstName(), player.getMiddleName(), 
				player.getLastName(), player.getCountry(), player.getDateOfBirth(), player.getEmailAddr());
	}	
}

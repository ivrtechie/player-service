package com.sportsnews.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.sportsnews.dto.Player;
import com.sportsnews.entity.PlayerEntity;
import com.sportsnews.repos.PlayerRepo;

@Service
public class PlayerServiceImpl implements PlayerService {

	private static final Logger LOGGER = LogManager.getLogger(PlayerServiceImpl.class);

	PlayerRepo playerRepo;

	public PlayerServiceImpl(PlayerRepo playerRepo) {
		super();
		this.playerRepo = playerRepo;
	}


	@Override
	public List<Player> fetchAllPlayer() {
		return convertEntityToDto(playerRepo.findAll());
	}


	@Override
	public List<Player> fetchByName(String name) {
		List<Player> playerList = convertEntityToDto(playerRepo.findAll());
		return playerList.stream().filter(searchFilterByName(name)).sorted(Comparator.comparing(Player::getId)).toList();
	}	


	private Predicate<Player> searchFilterByName(String keyword) {
		Predicate<Player> firstNamePredicate = input -> input.getFirstName()!= null &&  input.getFirstName().equalsIgnoreCase(keyword);
		Predicate<Player> lastNamePredicate = input -> input.getLastName()!= null &&  input.getLastName().equalsIgnoreCase(keyword);
		return firstNamePredicate.or(lastNamePredicate);
	}	


	@Override
	public List<Player> fetchByCountry(String country) {
		List<Player> playerList = convertEntityToDto(playerRepo.findAll());
		Predicate<Player> countryPredicate = input -> input.getCountry()!= null &&  input.getCountry().equalsIgnoreCase(country);

		return playerList.stream().filter(countryPredicate).toList();
	}


	private List<Player> convertEntityToDto(List<PlayerEntity> playeEntityList) {
		List<Player> playerList = new ArrayList<>();
		playeEntityList.forEach(playerEnty-> {
			playerList.add(new Player(playerEnty.getId(), playerEnty.getFirstName(), playerEnty.getMiddleName(),
					playerEnty.getLastName(), playerEnty.getCountry(), playerEnty.getDateOfBirth(), playerEnty.getEmailAddr(), playerEnty.getIsDeleted()));
		});
		return playerList;
	}

}

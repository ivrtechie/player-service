package com.sportsnews.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.sportsnews.constants.AppConstants;
import com.sportsnews.controller.exceptionhandler.InvalidDataException;
import com.sportsnews.controller.exceptionhandler.ResourceNotFoundException;
import com.sportsnews.dto.Player;
import com.sportsnews.entity.PlayerEntity;
import com.sportsnews.repos.PlayerRepo;
import com.sportsnews.validation.PlayerValidator;

@Service
public class PlayerServiceImpl implements PlayerService {

	private static final Logger LOGGER = LogManager.getLogger(PlayerServiceImpl.class);

	PlayerRepo playerRepo;
	PlayerValidator playerValidator;

	public PlayerServiceImpl(PlayerRepo playerRepo, PlayerValidator playerValidator) {
		super();
		this.playerRepo = playerRepo;
		this.playerValidator = playerValidator;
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


	@Override
	public List<Player> fetchByEmailAddr(String emailAddr) {
		List<Player> playerList = convertEntityToDto(playerRepo.findAll());
		Predicate<Player> emailAddrPredicate = input -> input.getEmailAddr()!= null &&  input.getEmailAddr().equalsIgnoreCase(emailAddr);
		return playerList.stream().filter(emailAddrPredicate).sorted(Comparator.comparing(Player::getEmailAddr)).toList();
	}

	private List<Player> convertEntityToDto(List<PlayerEntity> playeEntityList) {
		List<Player> playerList = new ArrayList<>();
		playeEntityList.forEach(playerEnty-> {
			playerList.add(new Player(playerEnty.getId(), playerEnty.getFirstName(), playerEnty.getMiddleName(),
					playerEnty.getLastName(), playerEnty.getCountry(), playerEnty.getDateOfBirth(), playerEnty.getEmailAddr(), playerEnty.getIsDeleted()));
		});
		return playerList;
	}


	@Override
	public List<Player> savePlayerInformation(Player player) {
		if(playerValidator.validate(player)) {
			LOGGER.info("Before saving player [{}]", player);

			if(!fetchByEmailAddr(player.getEmailAddr()).isEmpty())
				throw new InvalidDataException(AppConstants.INVALID_EMAILADDR.getAppConstant());

			PlayerEntity playerEnty = playerRepo.save(PlayerEntity.builder().firstName(player.getFirstName())
					.middleName(player.getMiddleName()).lastName(player.getLastName())
					.country(player.getCountry()).dateOfBirth(player.getDateOfBirth())
					.emailAddr(player.getEmailAddr()).isDeleted(player.getIsDeleted())	.build());
			return Arrays.asList(new Player(playerEnty.getId(), playerEnty.getFirstName(), playerEnty.getMiddleName(),
					playerEnty.getLastName(), playerEnty.getCountry(), playerEnty.getDateOfBirth(), playerEnty.getEmailAddr(), playerEnty.getIsDeleted()));
		} else {
			throw new InvalidDataException(AppConstants.INVALID_INPUT.getAppConstant());
		}
	}


	private PlayerEntity convertDtoToEntity(Player player) {
		return new PlayerEntity(player.getId(), player.getFirstName(), player.getMiddleName(),
				player.getLastName(), player.getCountry(), player.getDateOfBirth(), player.getEmailAddr(), player.getIsDeleted());
	}


	@Override
	public List<Player> updatePlayerInformation(Long id, Player player) {
		Optional<PlayerEntity> playerEntyFetch = playerRepo.findById(id);
		if(playerEntyFetch.isPresent()) {
			if(playerValidator.validate(player)) {
				LOGGER.info("Before saving player [{}]", player);
				PlayerEntity playerEnty = playerRepo.save(PlayerEntity.builder().id(id)
						.firstName(player.getFirstName())
						.middleName(player.getMiddleName()).lastName(player.getLastName())
						.country(player.getCountry()).dateOfBirth(player.getDateOfBirth())
						.emailAddr(player.getEmailAddr()).isDeleted(player.getIsDeleted())	.build());
				return Arrays.asList(new Player(playerEnty.getId(), playerEnty.getFirstName(), playerEnty.getMiddleName(),
						playerEnty.getLastName(), playerEnty.getCountry(), playerEnty.getDateOfBirth(), playerEnty.getEmailAddr(), playerEnty.getIsDeleted()));
			} else {
				throw new InvalidDataException(AppConstants.INVALID_INPUT.getAppConstant());
			}
		} else {
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant() + id);
		}
	}


	@Override
	public List<Player> deletePlayerInformation(Long id, Player player) {
		Optional<PlayerEntity> playerEntyFetch = playerRepo.findById(id);
		if(playerEntyFetch.isPresent()) {
			PlayerEntity playerEntity = playerEntyFetch.get();
			playerEntity.setIsDeleted(true); // Mark the tuple as isDeleted=true instead of deleting the record from DB.
			PlayerEntity playerEnty = playerRepo.save(playerEntity);
			return Arrays.asList(new Player(playerEnty.getId(), playerEnty.getFirstName(), playerEnty.getMiddleName(),
					playerEnty.getLastName(), playerEnty.getCountry(), playerEnty.getDateOfBirth(), playerEnty.getEmailAddr(), playerEnty.getIsDeleted()));
		} else {
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant() + id);
		}
	}


	@Override
	public Player fetchById(Long id) {
		Optional<PlayerEntity> playerEnty = playerRepo.findById(id);
		PlayerEntity playerEntity = playerEnty.orElseThrow(() -> new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant()+ id));
		return new Player(playerEntity.getId(), playerEntity.getFirstName(), playerEntity.getMiddleName(),
				playerEntity.getLastName(), playerEntity.getCountry(), playerEntity.getDateOfBirth(), playerEntity.getEmailAddr(), playerEntity.getIsDeleted());
	}
}

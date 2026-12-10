package com.sportsnews.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sportsnews.config.TrackExecution;
import com.sportsnews.constants.AppConstants;
import com.sportsnews.controller.exceptionhandler.NoContentException;
import com.sportsnews.controller.exceptionhandler.ResourceNotFoundException;
import com.sportsnews.dto.Player;
import com.sportsnews.model.ArcApiResponse;
import com.sportsnews.service.PlayerService;

import io.swagger.v3.oas.annotations.responses.ApiResponse;


@RestController
@Scope("request")
@RequestMapping("/players/catalog")
public class PlayerController {

	private static final Logger LOGGER = LogManager.getLogger(PlayerController.class);

	PlayerService playerService;

	public PlayerController(PlayerService playerService) {
		super();
		this.playerService = playerService;
	}


	@TrackExecution
	@ApiResponse(responseCode = "200", description = "Resource found")
	@ApiResponse(responseCode = "204", description = "Not Content")
	@GetMapping("/list")
	public ResponseEntity<ArcApiResponse<List<Player>>> fetchAllPlayers() {
		List<Player> playerList = playerService.fetchAllPlayer();
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.NO_CONTENT.getAppConstant());
			throw new NoContentException(AppConstants.NO_CONTENT.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}

	@ApiResponse(responseCode = "200", description = "Resource found")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/fetchname/{name}")
	public ResponseEntity<ArcApiResponse<List<Player>>> fetchByName(@PathVariable String name) {
		List<Player> playerList = playerService.fetchByName(name);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), name);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}	

	@TrackExecution
	@ApiResponse(responseCode = "201", description = "Resource created")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/save")
	public ResponseEntity<ArcApiResponse<List<Player>>> savePlayerInformation(@RequestBody Player player) {
		List<Player> playerList = playerService.savePlayerInformation(player);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), player);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.CREATED).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}	
	
	@TrackExecution
	@ApiResponse(responseCode = "200", description = "Resource found")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/fetchbycountry/{country}")
	public ResponseEntity<ArcApiResponse<List<Player>>> fetchByCountry(@PathVariable String country) {
		List<Player> playerList = playerService.fetchByCountry(country);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), country);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}


	@TrackExecution
	@ApiResponse(responseCode = "200", description = "Resource found")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/fetchbyemail/{emailAddr}")
	public ResponseEntity<ArcApiResponse<List<Player>>> fetchByEmailAddr(@PathVariable String emailAddr) {
		List<Player> playerList = playerService.fetchByEmailAddr(emailAddr);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), emailAddr);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}
	
	@TrackExecution
	@ApiResponse(responseCode = "200", description = "Resource Update")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/update/{id}")
	public ResponseEntity<ArcApiResponse<List<Player>>> updatePlayerInformation(@PathVariable Long id, @RequestBody Player player) {
		List<Player> playerList = playerService.updatePlayerInformation(id, player);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), id);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}		
	
	@TrackExecution
	@ApiResponse(responseCode = "200", description = "Resource Update")
	@ApiResponse(responseCode = "404", description = "Not Found")
	@PostMapping("/delete/{id}")
	public ResponseEntity<ArcApiResponse<List<Player>>> deletePlayerInformation(@PathVariable Long id, @RequestBody Player player) {
		List<Player> playerList = playerService.deletePlayerInformation(id, player);
		if(playerList.isEmpty()) {
			LOGGER.info(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), id);
			throw new ResourceNotFoundException(AppConstants.RESOURCE_NOT_FOUND.getAppConstant());
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(new ArcApiResponse<>(true, 200, AppConstants.SUCCESS.getAppConstant(), playerList, LocalDateTime.now()));
		}
	}	
	
}

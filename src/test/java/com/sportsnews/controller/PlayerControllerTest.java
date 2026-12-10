package com.sportsnews.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.sportsnews.constants.AppConstants;
import com.sportsnews.controller.exceptionhandler.NoContentException;
import com.sportsnews.controller.exceptionhandler.ResourceNotFoundException;
import com.sportsnews.dto.Player;
import com.sportsnews.model.ArcApiResponse;
import com.sportsnews.service.PlayerService;

class PlayerControllerTest {

	private final StubPlayerService playerService = new StubPlayerService();
	private PlayerController controller;
	private Player player;

	@BeforeEach
	void setUp() {
		controller = new PlayerController(playerService);
		player = new Player(1L, "Alex", null, "Morgan", "Canada", "1990-01-01", "alex@example.com", false);
	}

	@Test
	void fetchAllPlayersReturnsPlayersWhenAvailable() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response = controller.fetchAllPlayers();

		assertSuccessfulResponse(response, List.of(player));
	}

	@Test
	void fetchAllPlayersThrowsNoContentWhenNoPlayersAreAvailable() {
		NoContentException exception = assertThrows(NoContentException.class, () -> controller.fetchAllPlayers());

		assertEquals(AppConstants.NO_CONTENT.getAppConstant(), exception.getMessage());
	}

	@Test
	void fetchByNameReturnsMatchingPlayers() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response = controller.fetchByName("Alex");

		assertSuccessfulResponse(response, List.of(player));
		assertEquals("Alex", playerService.fetchedName);
	}

	@Test
	void fetchByNameThrowsNotFoundWhenNoPlayersMatch() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> controller.fetchByName("Unknown"));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals("Unknown", playerService.fetchedName);
	}

	@Test
	void fetchByCountryReturnsMatchingPlayers() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response = controller.fetchByCountry("Canada");

		assertSuccessfulResponse(response, List.of(player));
		assertEquals("Canada", playerService.fetchedCountry);
	}

	@Test
	void fetchByCountryThrowsNotFoundWhenNoPlayersMatch() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> controller.fetchByCountry("Unknown"));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals("Unknown", playerService.fetchedCountry);
	}

	@Test
	void savePlayerInformationReturnsCreatedResponseWhenPlayerIsSaved() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response = controller.savePlayerInformation(player);

		assertSuccessfulResponse(response, List.of(player), HttpStatus.CREATED);
		assertEquals(player, playerService.savedPlayer);
	}

	@Test
	void savePlayerInformationThrowsNotFoundWhenNoPlayerIsSaved() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> controller.savePlayerInformation(player));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals(player, playerService.savedPlayer);
	}

	@Test
	void fetchByEmailAddrReturnsMatchingPlayers() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response = controller.fetchByEmailAddr("alex@example.com");

		assertSuccessfulResponse(response, List.of(player));
		assertEquals("alex@example.com", playerService.fetchedEmailAddr);
	}

	@Test
	void fetchByEmailAddrThrowsNotFoundWhenNoPlayersMatch() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> controller.fetchByEmailAddr("unknown@example.com"));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals("unknown@example.com", playerService.fetchedEmailAddr);
	}

	@Test
	void updatePlayerInformationReturnsUpdatedResponseWhenPlayerIsUpdated() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response =
				controller.updatePlayerInformation(1L, player);

		assertSuccessfulResponse(response, List.of(player));
		assertEquals(1L, playerService.updatedId);
		assertEquals(player, playerService.updatedPlayer);
	}

	@Test
	void updatePlayerInformationThrowsNotFoundWhenNoPlayerIsUpdated() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class,
				() -> controller.updatePlayerInformation(99L, player));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals(99L, playerService.updatedId);
		assertEquals(player, playerService.updatedPlayer);
	}

	@Test
	void deletePlayerInformationReturnsDeletedResponseWhenPlayerIsDeleted() {
		playerService.players = List.of(player);

		ResponseEntity<ArcApiResponse<List<Player>>> response =
				controller.deletePlayerInformation(1L, player);

		assertSuccessfulResponse(response, List.of(player));
		assertEquals(1L, playerService.deletedId);
		assertEquals(player, playerService.deletedPlayer);
	}

	@Test
	void deletePlayerInformationThrowsNotFoundWhenNoPlayerIsDeleted() {
		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class,
				() -> controller.deletePlayerInformation(99L, player));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant(), exception.getMessage());
		assertEquals(99L, playerService.deletedId);
		assertEquals(player, playerService.deletedPlayer);
	}

	private void assertSuccessfulResponse(ResponseEntity<ArcApiResponse<List<Player>>> response,
			List<Player> expectedPlayers) {
		assertSuccessfulResponse(response, expectedPlayers, HttpStatus.OK);
	}

	private void assertSuccessfulResponse(ResponseEntity<ArcApiResponse<List<Player>>> response,
			List<Player> expectedPlayers, HttpStatus expectedStatus) {
		assertEquals(expectedStatus, response.getStatusCode());
		ArcApiResponse<List<Player>> body = response.getBody();
		assertNotNull(body);
		assertTrue(body.isSuccess());
		assertEquals(200, body.getStatus());
		assertEquals(AppConstants.SUCCESS.getAppConstant(), body.getMessage());
		assertEquals(expectedPlayers, body.getData());
		assertEquals(Boolean.FALSE, body.getData().get(0).getIsDeleted());
		assertNotNull(body.getTimestamp());
	}

	private static class StubPlayerService implements PlayerService {

		private List<Player> players = List.of();
		private String fetchedName;
		private String fetchedCountry;
		private String fetchedEmailAddr;
		private Player savedPlayer;
		private Long updatedId;
		private Player updatedPlayer;
		private Long deletedId;
		private Player deletedPlayer;

		@Override
		public List<Player> fetchAllPlayer() {
			return players;
		}

		@Override
		public List<Player> fetchByName(String name) {
			fetchedName = name;
			return players;
		}

		@Override
		public List<Player> fetchByCountry(String country) {
			fetchedCountry = country;
			return players;
		}

		@Override
		public List<Player> fetchByEmailAddr(String emailAddr) {
			fetchedEmailAddr = emailAddr;
			return players;
		}

		@Override
		public List<Player> savePlayerInformation(Player player) {
			savedPlayer = player;
			return players;
		}

		@Override
		public Player fetchById(Long id) {
			return null;
		}

		@Override
		public List<Player> updatePlayerInformation(Long id, Player player) {
			updatedId = id;
			updatedPlayer = player;
			return players;
		}

		@Override
		public List<Player> deletePlayerInformation(Long id, Player player) {
			deletedId = id;
			deletedPlayer = player;
			return players;
		}
	}
}

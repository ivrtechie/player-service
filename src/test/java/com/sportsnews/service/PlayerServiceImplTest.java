package com.sportsnews.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.sportsnews.constants.AppConstants;
import com.sportsnews.controller.exceptionhandler.InvalidDataException;
import com.sportsnews.controller.exceptionhandler.ResourceNotFoundException;
import com.sportsnews.dto.Player;
import com.sportsnews.entity.PlayerEntity;
import com.sportsnews.repos.PlayerRepo;
import com.sportsnews.validation.PlayerValidator;

class PlayerServiceImplTest {

	private PlayerRepo playerRepo;
	private PlayerValidator playerValidator;
	private PlayerServiceImpl service;
	private Player player;
	private PlayerEntity entity;

	@BeforeEach
	void setUp() {
		playerRepo = mock(PlayerRepo.class);
		playerValidator = mock(PlayerValidator.class);
		service = new PlayerServiceImpl(playerRepo, playerValidator);
		player = new Player(1L, "Alex", null, "Morgan", "Canada", "01-01-1990",
				"alex@example.com", false);
		entity = PlayerEntity.builder()
				.id(1L)
				.firstName("Alex")
				.middleName(null)
				.lastName("Morgan")
				.country("Canada")
				.dateOfBirth("01-01-1990")
				.emailAddr("alex@example.com")
				.isDeleted(false)
				.build();
	}

	@Test
	void fetchByIdReturnsPlayerWhenFound() {
		when(playerRepo.findById(1L)).thenReturn(Optional.of(entity));

		Player result = service.fetchById(1L);

		assertEquals(player, result);
	}

	@Test
	void fetchByIdThrowsWhenPlayerIsMissing() {
		when(playerRepo.findById(99L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> service.fetchById(99L));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant() + 99L, exception.getMessage());
	}

	@Test
	void updatePlayerInformationUpdatesExistingPlayer() {
		when(playerRepo.findById(1L)).thenReturn(Optional.of(entity));
		when(playerValidator.validate(player)).thenReturn(true);
		when(playerRepo.save(any(PlayerEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

		List<Player> result = service.updatePlayerInformation(1L, player);

		assertEquals(1, result.size());
		assertEquals(player, result.get(0));
		verify(playerRepo).save(any(PlayerEntity.class));
	}

	@Test
	void updatePlayerInformationThrowsWhenPlayerIsMissing() {
		when(playerRepo.findById(99L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> service.updatePlayerInformation(99L, player));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant() + 99L, exception.getMessage());
	}

	@Test
	void updatePlayerInformationThrowsWhenPlayerIsInvalid() {
		when(playerRepo.findById(1L)).thenReturn(Optional.of(entity));
		when(playerValidator.validate(player)).thenReturn(false);

		InvalidDataException exception = assertThrows(
				InvalidDataException.class, () -> service.updatePlayerInformation(1L, player));

		assertEquals(AppConstants.INVALID_INPUT.getAppConstant(), exception.getMessage());
	}

	@Test
	void deletePlayerInformationMarksExistingPlayerDeleted() {
		when(playerRepo.findById(1L)).thenReturn(Optional.of(entity));
		when(playerRepo.save(any(PlayerEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

		List<Player> result = service.deletePlayerInformation(1L, player);

		assertEquals(1, result.size());
		assertTrue(entity.getIsDeleted());
		assertTrue(result.get(0).getIsDeleted());
		verify(playerRepo).save(entity);
	}

	@Test
	void deletePlayerInformationThrowsWhenPlayerIsMissing() {
		when(playerRepo.findById(99L)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(
				ResourceNotFoundException.class, () -> service.deletePlayerInformation(99L, player));

		assertEquals(AppConstants.RESOURCE_NOT_FOUND.getAppConstant() + 99L, exception.getMessage());
	}
}

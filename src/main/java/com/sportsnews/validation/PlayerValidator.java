package com.sportsnews.validation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.sportsnews.constants.AppConstants;
import com.sportsnews.controller.exceptionhandler.InvalidDataException;
import com.sportsnews.dto.Player;

@Component
public class PlayerValidator {

	enum validationSet {FIRSTNAME, LASTNAME, EMAILADDR, DATEOFBIRTH, COUNTRY}
	private static final Pattern EMAIL_PATTERN =
			Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

	public boolean validate(Player player) {
		boolean result = validateEmailAddr(player);
		result = validateFirstNameLastName(player);
		result = validateCountry(player);
		result = validateDateOfBirth(player);
		return result;
	}

	private boolean validateEmailAddr(Player player) {

		if(player.getEmailAddr() == null || player.getEmailAddr().isBlank()
				|| !EMAIL_PATTERN.matcher(player.getEmailAddr()).matches())
			throw new InvalidDataException(AppConstants.INVALID_EMAILADDR.getAppConstant());
		else
			return true;
	}

	private boolean validateFirstNameLastName(Player player) {
		if(player.getFirstName() == null || player.getFirstName().isBlank() ||
				player.getLastName() == null || player.getLastName().isBlank())
			throw new InvalidDataException(AppConstants.INVALID_INPUT.getAppConstant());
		else
			return true;
	}

	private boolean validateCountry(Player player) {
		if(player.getCountry() == null || player.getCountry().isBlank())
			throw new InvalidDataException(AppConstants.INVALID_INPUT.getAppConstant());
		else
			return true;
	}

	private boolean validateDateOfBirth(Player player) {
		final DateTimeFormatter formatter =
				new DateTimeFormatterBuilder()
						.appendPattern("MM-dd-uuuu")
						.toFormatter()
						.withResolverStyle(ResolverStyle.STRICT);
		if (player.getDateOfBirth() == null || player.getDateOfBirth().isBlank()) {
			throw new InvalidDataException(AppConstants.INVALID_DATE.getAppConstant());
		}
		try {
			LocalDate dob = LocalDate.parse(player.getDateOfBirth(), formatter);
			if (dob.isAfter(LocalDate.now()))
				throw new InvalidDataException(AppConstants.INVALID_FUTURE_DOB.getAppConstant());
			else
				return true;
		} catch (DateTimeParseException e) {
			throw new InvalidDataException(AppConstants.INVALID_DATE.getAppConstant());
		}
	}
}

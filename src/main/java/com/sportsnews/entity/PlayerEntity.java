package com.sportsnews.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerEntity {

	private Long id;
	private String firstName;
	private String middleName;
	private String lastName;
	private String country;
	private String dateOfBirth;
    private String emailAddr;
}

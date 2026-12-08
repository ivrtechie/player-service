package com.sportsnews.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerAvailability {

	private Long id;
	private String firstName;
	private String middleName;
	private String lastName;
	private String country;
	private String dateOfBirth;
    private String emailAddr;
    private Boolean isDeleted;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

}

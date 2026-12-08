package com.sportsnews.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tbl_player")
public class PlayerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

    @Column(name = "firstName", insertable = true, updatable = true, length = 35, unique = false, nullable = false)
	private String firstName;

    @Column(name = "middleName", insertable = true, updatable = true, length = 35, unique = false, nullable = false)
	private String middleName;

    @Column(name = "lastName", insertable = true, updatable = true, length = 35, unique = false, nullable = false)
	private String lastName;

    @Column(name = "country", insertable = true, updatable = true, length = 35, unique = false, nullable = false)
	private String country;
    @Column(name = "dateOfBirth", insertable = true, updatable = true, length = 15, unique = false, nullable = false)
	private String dateOfBirth;

    @Column(name = "emailAddr", insertable = true, updatable = true, length = 50, unique = true, nullable = false)
    private String emailAddr;

    @Column(name = "isDeleted", insertable = true, updatable = true, length = 15, unique = false, nullable = false)
    private Boolean isDeleted;
}

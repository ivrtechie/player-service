package com.sportsnews.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This entity would be the transactional record entity so that player(s) availability can be maintained
 * e.g.
 * 1|2026-12-01|2026-12-31|Vacation --> Indicates Players un-availibility within the time period.
 * 2|2026-12-01|                  | Injury --> Indicates Players un-availibility from start date till infinite period as empty end date time.
 * 3|2026-11-01|2026-11-30|Vacation --> Indicates Players un-availibility within the time period.
 *
 * No record found indicates availability of the player.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_player_availability")
public class PlayerAvailabilityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private PlayerEntity playerEntity;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String description;

}

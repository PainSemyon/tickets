package org.example.tickets.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tickets")
@Data
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String origin;

    private String originName;

    private String destination;

    private String destinationName;

    private LocalDateTime departure;

    private LocalDateTime arrival;

    private String carrier;

    private Integer stops;

    private Integer price;
}

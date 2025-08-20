package org.example.tickets.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Данные о билетах в точности в том формате, в каком они находятся в исходном файле
 */
@Data
@Builder
@AllArgsConstructor
public class TicketDto {

    private String origin;

    @JsonProperty("origin_name")
    private String originName;

    private String destination;

    @JsonProperty("destination_name")
    private String destinationName;

    @JsonProperty("departure_date")
    private String departureDate;

    @JsonProperty("departure_time")
    private String departureTime;

    @JsonProperty("arrival_date")
    private String arrivalDate;

    @JsonProperty("arrival_time")
    private String arrivalTime;

    private String carrier;

    private Integer stops;

    private Integer price;

    @JsonCreator
    public TicketDto() {
        super();
    }
}

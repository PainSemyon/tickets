package org.example.tickets.mapper;

import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.TicketDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.ReportingPolicy;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        componentModel = "spring"
)
public interface TicketsMapper {

    DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd.MM.yy H:m");

    @Mapping(target = "departure", expression = """
            java(java.time.LocalDateTime.parse(dto.getDepartureDate() + " " + dto.getDepartureTime(), DTF))
            """)
    @Mapping(target = "arrival", expression = """
            java(java.time.LocalDateTime.parse(dto.getArrivalDate() + " " + dto.getArrivalTime(), DTF))
            """)
    Ticket toEntity(TicketDto dto);

    List<Ticket> toEntities(List<TicketDto> dtos);
}

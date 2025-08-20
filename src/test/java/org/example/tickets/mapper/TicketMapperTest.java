package org.example.tickets.mapper;

import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.TicketDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = {"tickets.autorun.enabled=false"})
public class TicketMapperTest {

    @Autowired
    private TicketsMapper ticketsMapper;

    @Test
    public void testMapTickets() {
        TicketDto ticketDto = TicketDto.builder()
                .origin("VVO")
                .originName("Владивосток")
                .destination("TLV")
                .destinationName("Тель-Авив")
                .departureDate("12.05.18")
                .departureTime("16:20")
                .arrivalDate("13.05.18")
                .arrivalTime("2:10")
                .carrier("TK")
                .stops(3)
                .price(12400)
        .build();
        Ticket ticket = ticketsMapper.toEntities(List.of(ticketDto)).get(0);
        assertEquals(ticketDto.getOriginName(), ticket.getOriginName());
        assertEquals(ticketDto.getDestinationName(), ticket.getDestinationName());
        assertEquals(ticketDto.getDepartureDate() + " " + ticketDto.getDepartureTime(),
                ticket.getDeparture().format(TicketsMapper.DTF));
        assertEquals(ticketDto.getArrivalDate() + " 0" + ticketDto.getArrivalTime(),
                ticket.getArrival().format(DateTimeFormatter.ofPattern("dd.MM.yy HH:mm")));
    }
}

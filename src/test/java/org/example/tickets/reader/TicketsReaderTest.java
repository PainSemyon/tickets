package org.example.tickets.reader;

import org.example.tickets.dto.TicketDto;
import org.example.tickets.service.TicketsReader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

@SpringBootTest(properties = {"tickets.autorun.enabled=false"})
public class TicketsReaderTest {

    @Autowired
    private TicketsReader ticketsReader;

    @Test
    public void testTicketsRead() {
        List<TicketDto> ticketDtos = ticketsReader.retrieveTickets("test.json");
        List<TicketDto> expected = List.of(TicketDto.builder()
                        .origin("VVO")
                        .originName("Владивосток")
                        .destination("TLV")
                        .destinationName("Тель-Авив")
                        .departureDate("12.05.18")
                        .departureTime("16:20")
                        .arrivalDate("12.05.18")
                        .arrivalTime("22:10")
                        .carrier("TK")
                        .stops(3)
                        .price(12400)
                .build());
        assertIterableEquals(expected, ticketDtos);
    }
}

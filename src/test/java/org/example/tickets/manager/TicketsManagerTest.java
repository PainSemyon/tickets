package org.example.tickets.manager;

import org.example.tickets.dto.MinTimeDto;
import org.example.tickets.dto.TicketDto;
import org.example.tickets.repository.TicketsRepository;
import org.example.tickets.service.TicketsReader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest(properties = {"tickets.autorun.enabled=false"})
public class TicketsManagerTest {

    @Autowired
    private TicketsManager ticketsManager;

    @MockitoBean
    private TicketsReader ticketsReader;

    @MockitoBean
    private TicketsRepository ticketsRepository;

    @Test
    public void testTicketsManager() {
        String file = "file";
        List<TicketDto> ticketDtos =
                List.of(
                        TicketDto.builder()
                                .carrier("c1")
                                .price(100)
                                .departureDate("10.05.21")
                                .departureTime("18:30")
                                .arrivalDate("11.05.21")
                                .arrivalTime("5:40")
                                .build(),
                        TicketDto.builder()
                                .carrier("c2")
                                .price(200)
                                .departureDate("10.10.21")
                                .departureTime("12:30")
                                .arrivalDate("10.10.21")
                                .arrivalTime("17:5")
                                .build());
        when(ticketsReader.retrieveTickets(eq(file))).thenReturn(ticketDtos);
        when(ticketsRepository.saveAll(anyList())).thenReturn(null);
        when(ticketsRepository.getMinTimeByCarrier(anyString(), anyString()))
                .thenReturn(List.of(new MinTimeDto("c1", 300)));
        when(ticketsRepository.getDiffBetweenAverageAndMedian(anyString(), anyString()))
                .thenReturn(155.);
        String result = ticketsManager.calculate(file);
        assertTrue(result.contains("300") && result.contains("155"));
    }
}

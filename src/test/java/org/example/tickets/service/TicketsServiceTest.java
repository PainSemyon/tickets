package org.example.tickets.service;

import org.example.tickets.TicketsApplication;
import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.MinTimeDto;
import org.example.tickets.repository.TicketsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(properties = {"tickets.autorun.enabled=false"})
public class TicketsServiceTest {

    @Autowired
    private TicketsService ticketsService;

    @Autowired
    private TicketsRepository ticketsRepository;

    @Test
    public void testTicketsService() {
        TicketsApplication.main(new String[]{});

        String city1 = "Владивосток";
        String city2 = "Тель-Авив";
        List<Ticket> tickets = ticketsRepository.findAll();
        List<Ticket> filteredByCity = tickets.stream().filter(ticket ->
                (city1.equals(ticket.getOriginName()) && city2.equals(ticket.getDestinationName())) ||
                (city2.equals(ticket.getOriginName()) && city1.equals(ticket.getDestinationName())))
                .collect(Collectors.toList());

        List<MinTimeDto> minTimeDtos = ticketsService.getMinTimeByCarrier(city1, city2);
        minTimeDtos.stream().forEach(minTimeDto -> assertFalse(existsFaster(filteredByCity, minTimeDto.carrier(), minTimeDto.minTime())));

        Double diff = ticketsService.getDiffBetweenAverageAndMedian(city1, city2);
        List<Integer> prices = filteredByCity.stream().map(Ticket::getPrice).sorted().toList();
        Double average = prices.stream().mapToDouble(x -> x).average().orElse(0.0);
        Double expectedMedian = average - diff;
        int n = prices.size();
        int middle = n / 2;
        if (n % 2 == 0) {
            assertEquals(expectedMedian, (prices.get(middle - 1) + prices.get(middle)) / 2);
        } else {
            assertEquals(expectedMedian, prices.get(middle));
        }
    }

    private boolean existsFaster(List<Ticket> tickets, String carrier, Integer time) {
       return tickets.stream().filter(ticket -> carrier.equals(ticket.getCarrier()) &&
                ChronoUnit.MINUTES.between(ticket.getDeparture(), ticket.getArrival()) < time).findFirst().isPresent();
    }
}

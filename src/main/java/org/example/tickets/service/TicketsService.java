package org.example.tickets.service;

import lombok.RequiredArgsConstructor;
import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.MinTimeDto;
import org.example.tickets.repository.TicketsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Предоставляет методы для работы с объектами базы данных
 */
@Service
@RequiredArgsConstructor
public class TicketsService {

    private final TicketsRepository ticketsRepository;

    /**
     *
     * @param tickets данные о билетах, подготовленные к записи в базу
     */
    @Transactional
    public void saveTickets(List<Ticket> tickets) {
        ticketsRepository.saveAll(tickets);
    }

    /**
     *
     * @param city1
     * @param city2
     * @return минимальное время перелета между city1 и city2 для каждого перевозчика
     */
    @Transactional(readOnly = true)
    public List<MinTimeDto> getMinTimeByCarrier(String city1, String city2) {
        return ticketsRepository.getMinTimeByCarrier(city1, city2);
    }

    /**
     *
     * @param city1
     * @param city2
     * @return среднее значение стоимости билетов для перелета между city1 и city2 минус медианное значение
     */
    @Transactional(readOnly = true)
    public Double getDiffBetweenAverageAndMedian(String city1, String city2) {
        return ticketsRepository.getDiffBetweenAverageAndMedian(city1, city2);
    }
}

package org.example.tickets.manager;

import lombok.RequiredArgsConstructor;
import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.MinTimeDto;
import org.example.tickets.dto.TicketDto;
import org.example.tickets.mapper.TicketsMapper;
import org.example.tickets.service.TicketsReader;
import org.example.tickets.service.TicketsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Последовательно вызывает требуемые для получения данных и вычисления сервисы, выдает результат
 */
@Service
@RequiredArgsConstructor
public class TicketsManager {

    private final TicketsReader ticketsReader;

    private final TicketsMapper ticketsMapper;

    private final TicketsService ticketsService;

    /**
     *
     * @param file путь к файлу с исходными данными (по умолчанию берется файл tickets.json из ресурсов)
     * @return строка, содержащая все ответы
     */
    public String calculate(String file) {
        List<TicketDto> ticketDtos = ticketsReader.retrieveTickets(file);
        List<Ticket> tickets = ticketsMapper.toEntities(ticketDtos);
        ticketsService.saveTickets(tickets);
        StringBuilder result = new StringBuilder("| Перевозчик | Минимальное время |\n");
        List<MinTimeDto> minTimeDtos = ticketsService.getMinTimeByCarrier("Владивосток", "Тель-Авив");
        result.append(minTimeDtos.stream().map(minTimeDto -> "| " + minTimeDto.carrier() + "         |      " + minTimeDto.minTime() + " минут    |\n").collect(Collectors.joining()));
        Double diff = ticketsService.getDiffBetweenAverageAndMedian("Владивосток", "Тель-Авив");
        result.append("Разница между средней ценой и медианой (средняя цена минус медиана) составляет " + diff + "\n");
        return result.toString();
    }
}

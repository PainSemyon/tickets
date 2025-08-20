package org.example.tickets.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.tickets.dto.TicketDto;
import org.example.tickets.dto.TicketListDto;
import org.example.tickets.exception.FileReadException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class TicketsReader {

    /**
     *
     * @param file путь к файлу с исходными данными (по умолчанию берется файл tickets.json из ресурсов)
     * @return список билетов, преобразованный в dto
     */
    public List<TicketDto> retrieveTickets(String file) {
        try {
            String json = new String(getClass().getClassLoader().getResourceAsStream(file).readAllBytes());
            ObjectMapper mapper = new ObjectMapper();
            TicketListDto ticketListDto = mapper.readValue(json, TicketListDto.class);
            return ticketListDto.getTickets();
        } catch (IOException e) {
            throw new FileReadException("Error while reading file: " + e.getMessage());
        }
    }
}

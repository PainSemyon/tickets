package org.example.tickets.dto;

import lombok.Data;

import java.util.List;

@Data
public class TicketListDto {

    private List<TicketDto> tickets;
}

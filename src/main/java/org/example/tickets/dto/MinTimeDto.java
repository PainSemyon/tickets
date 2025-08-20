package org.example.tickets.dto;

/**
 * Объект, содержащий минимальное время полета для каждого перевозчика
 *
 * @param carrier перевозчик
 * @param minTime время в минутах
 */
public record MinTimeDto(String carrier, Integer minTime) {

}

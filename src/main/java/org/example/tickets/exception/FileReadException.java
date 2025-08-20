package org.example.tickets.exception;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FileReadException extends RuntimeException {

    public FileReadException(String message) {
        super(message);
        log.error(message);
    }
}

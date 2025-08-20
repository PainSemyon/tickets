package org.example.tickets;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest(properties = {"tickets.autorun.enabled=false"})
public class TicketsApplicationTest {

    @Test
    public void testTicketsApplication() {
        assertDoesNotThrow(() -> TicketsApplication.main(new String[]{}));
    }
}

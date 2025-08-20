package org.example.tickets.manager;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * Автозапуск приложения. Отключается установкой свойства tickets.autorun.enabled=false (например в тестах)
 */
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "tickets.autorun", name = "enabled", havingValue = "true", matchIfMissing = true)
public class TicketsAutorun implements CommandLineRunner {

    private final TicketsManager ticketsManager;

    @Override
    public void run(String... args) {
        String file = (args == null || args.length == 0 || args[0] == null) ? "tickets.json" : args[0];
        System.out.println(ticketsManager.calculate(file));
    }
}

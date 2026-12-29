package com.hirenest.ai.config;


import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;


@Component
public class LoggedInUsersMetrics {

    private final AtomicInteger loggedInUsers = new AtomicInteger(0);

    public LoggedInUsersMetrics(MeterRegistry meterRegistry) {

        Gauge.builder(
                        "hirenest_users_logged_in",
                        loggedInUsers,
                        AtomicInteger::get
                )
                .description("Currently logged-in HireNest users")
                .register(meterRegistry);
    }

    public void userLoggedIn() {
        loggedInUsers.incrementAndGet();
    }

    public void userLoggedOut() {
        loggedInUsers.updateAndGet(value ->
                Math.max(0, value - 1)
        );
    }
}
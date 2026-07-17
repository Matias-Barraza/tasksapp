package com.matiasbarraza.tasksapp.factory;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public final class TestClock {

    public static final Clock CLOCK =
            Clock.fixed(
                    Instant.parse("2026-07-07T12:00:00Z"),
                    ZoneOffset.UTC);

    public static final LocalDateTime NOW =
            LocalDateTime.now(CLOCK);

    private TestClock() {
    }
}
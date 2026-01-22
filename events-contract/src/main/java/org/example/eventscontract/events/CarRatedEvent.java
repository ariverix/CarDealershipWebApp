package org.example.eventscontract.events;

import java.io.Serializable;

public record CarRatedEvent(
        Long carId,
        Integer score,
        String verdict
) implements Serializable {}

package org.example.eventscontract.events;


import java.io.Serializable;

public record CarDeletedEvent(Long carId) implements Serializable {}
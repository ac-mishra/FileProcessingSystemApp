package com.smartfile.events;

public record ProcessingEvent(

        EventType type,

        Object data

) {
}
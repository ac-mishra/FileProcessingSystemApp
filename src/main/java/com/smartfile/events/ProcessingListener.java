package com.smartfile.events;

@FunctionalInterface
public interface ProcessingListener {

    void onEvent(ProcessingEvent event);

}
package com.smartfile.events;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class EventBus {

    private static final EventBus INSTANCE = new EventBus();

    private final List<ProcessingListener> listeners =
            new CopyOnWriteArrayList<>();

    private EventBus() {
    }

    public static EventBus getInstance() {

        return INSTANCE;

    }

    public void register(ProcessingListener listener) {

        listeners.add(listener);

    }

    public void unregister(ProcessingListener listener) {

        listeners.remove(listener);

    }

    public void publish(ProcessingEvent event) {

        for (ProcessingListener listener : listeners) {

            listener.onEvent(event);

        }

    }

}
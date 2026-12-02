package com.thetrustyservant.core;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;


public final class CancellationSource {

    private volatile boolean cancelled;
    private final List<Runnable> callbacks = new CopyOnWriteArrayList<>();
    private final CancellationToken token = new CancellationToken(this);

    public CancellationToken token() {
        return token;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        if (cancelled) return;
        cancelled = true;
        callbacks.forEach(Runnable::run);
    }

    Runnable register(Runnable callback) {
        if (cancelled) {
            callback.run();
            return () -> {};
        }
        callbacks.add(callback);
        return () -> callbacks.remove(callback);
    }
}
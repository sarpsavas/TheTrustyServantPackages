package com.thetrustyservant.core;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;

public final class CancellationToken {

    public static final CancellationToken NONE = new CancellationToken(null);

    private final CancellationSource source;

    CancellationToken(CancellationSource source) {
        this.source = source;
    }

    public boolean isCancelled() {
        return source != null && source.isCancelled();
    }

    public void throwIfCancelled() {
        if (isCancelled()) {
            throw new CancellationException("Operation was cancelled");
        }
    }

    public Runnable onCancel(Runnable callback) {
        return source == null ? () -> {} : source.register(callback);
    }
}
package com.yellog.EGL;

import com.yellog.Listener;

public class Timer {

    private long time;
    private final long deltaTime;

    private final Listener listener;

    public Timer(long deltaTime, Listener listener) {
        this.deltaTime = deltaTime;
        this.listener = listener;
        this.time = System.currentTimeMillis();
    }

    public void update() {
        if (System.currentTimeMillis() - time >= deltaTime) {
            time = System.currentTimeMillis();
            listener.listen();
        }
    }

}

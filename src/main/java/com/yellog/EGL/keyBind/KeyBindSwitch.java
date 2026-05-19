package com.yellog.EGL.keyBind;

import com.yellog.Listener;

import java.util.function.Consumer;

public class KeyBindSwitch extends KeyBind {

    private final Consumer<Boolean> consumer;

    private static final Listener listener = () -> {};

    public KeyBindSwitch(Key key, Consumer<Boolean> consumer) {
        super(key, listener);
        this.consumer = consumer;
    }

    @Override
    public void keyTyped(boolean state) {
        consumer.accept(state);
    }
}

package com.yellog.EGL.keyBind;

import com.yellog.Listener;

import java.util.function.BiConsumer;

public class KeyBindBiSwitch<T> extends KeyBind {

    private final BiConsumer<Boolean, T> consumer;
    private final T object;

    private static final Listener listener = () -> {};

    public KeyBindBiSwitch(Key key, BiConsumer<Boolean, T> consumer, T object) {
        super(key, listener);
        this.consumer = consumer;
        this.object = object;
    }

    @Override
    public void keyTyped(boolean state) {
        consumer.accept(state, object);
        System.out.println(state);
    }
}

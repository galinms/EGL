package com.yellog.EGL.keyBind;

import com.yellog.Listener;
import com.yellog.point.point2.Point2I;

import java.util.Objects;

public class KeyBind {

    public final Key key;
    private final Listener listener;

    public KeyBind(Key key, Listener listener) {
        this.key = key;
        this.listener = listener;
    }

    public void keyTyped(boolean state) {
        listener.listen();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof KeyBind keyBind)) return false;
        return key.equals(keyBind.key) && Objects.equals(listener, keyBind.listener);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, listener);
    }

    public static class Key {

        public final int key;
        public final boolean state;
        public final Point2I delay;

        public Key(int key, boolean state, Point2I delay) {
            this.key = key;
            this.state = state;
            this.delay = delay;
        }

        public Key(int key, Point2I delay) {
            this(key, false, delay);
        }

        public Key(int key) {
            this(key, false, Point2I.point0());
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Key key1)) return false;
            return key == key1.key && state == key1.state && Objects.equals(delay, key1.delay);
        }

        @Override
        public int hashCode() {
            return Objects.hash(key, state, delay);
        }

        @Override
        public String toString() {
            return "Key{" +
                    "key=" + key +
                    ", state=" + state +
                    ", delay=" + delay +
                    '}';
        }
    }

}

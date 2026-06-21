package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;
import com.yellog.EGL.keyBind.KeyBind;
import com.yellog.EGL.menus.EButton;
import com.yellog.EGL.menus.IButtonListener;
import com.yellog.point.point2.Point2D;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Keyboard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class KeyboardInfo {

    private final List<Key> keys = new ArrayList<>();

    private final List<IKeyBind> binds = new ArrayList<>();

    public void addIKeyBind(IKeyBind bind) {
        this.binds.add(bind);
    }

    public void removeIKeyBind(IKeyBind bind) {
        this.binds.remove(bind);
    }

    public List<IKeyBind> getIKeyBinds() {
        return new ArrayList<>(binds);
    }

    public void update() {
        if (Keyboard.next()) {
            int key = Keyboard.getEventKey();
            boolean keyState = Keyboard.getEventKeyState();

            for (IKeyBind bind : binds) bind.updateKeyBind(key, keyState, keys);

            setKey(key, keyState);
        }
    }

    public static class Key {

        public final int key;
        boolean isPressed = false;
        private long delay;

        public Key(int key) {
            this.key = key;
            this.delay = System.currentTimeMillis();
        }

        public long getDelay() {
            return System.currentTimeMillis() - delay;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Key key1)) return false;
            return key == key1.key;
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(key);
        }

        @Override
        public String toString() {
            return String.valueOf(key);
        }
    }

    public Key getKey(int key) {
        for (Key k : keys) if (k.key == key) return k;
        Key k = new Key(key);
        keys.add(k);
        return k;
    }

    public boolean isKeysEquals(List<KeyBind.Key> keys) {
        for (KeyBind.Key key : keys) {
            Key k = getKey(key.key);
            if (key.delay.getX() > k.delay || k.delay > key.delay.getY()) return false;
        }
        return true;
    }

    private void setKey(int key, boolean isPressed) {
        for (Key k : keys) if (k.key == key) {
            if (isPressed != k.isPressed) k.delay = 0;
            k.isPressed = isPressed;
            return;
        }
        Key k = new Key(key);
        k.isPressed = isPressed;
        keys.add(k);
    }

    public static void main(String[] args) throws LWJGLException {

        IButtonListener listener = new IButtonListener() {
            @Override
            public void buttonDown(int id) {
                System.out.println(id + ": up");
            }

            @Override
            public void buttonUp(int id) {
                System.out.println(id + ": down");
            }
        };

        EGLHelper.core = new Core() {
            @Override
            public void load() {

            }

            @Override
            public void unload() {

            }

            final EButton b = new EButton(new Point2D(100, 100), new Point2D(100, 200), 0, listener);

            @Override
            public boolean update() {
                b.update();
                b.draw();
                return true;
            }
        };

        EGLHelper.settings.enableBlend = true;

        EGLHelper.load();
        EGLHelper.run();
    }

}

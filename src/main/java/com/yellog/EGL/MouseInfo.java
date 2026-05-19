package com.yellog.EGL;

import com.yellog.Listener;
import com.yellog.point.point2.Point2I;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

public final class MouseInfo {

    MouseInfo() {
        for (int i = 0; i < 3; i++) buttons.add(new Button(i));
    }

    public final Point2I position = Point2I.point0(), lastPosition = Point2I.point0();
    public int scroll = 0;

    private final List<Button> buttons = new ArrayList<>();

    private final List<Listener> listeners = new ArrayList<>();

    public void addMouseMoveListener(Listener listener) {
        this.listeners.add(listener);
    }

    public void removeMouseMoveListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public boolean isButtonPress(int id) {
        return buttons.get(id).isPress;
    }

    public boolean isFirstTick(int id) {
        return buttons.get(id).isFirstTick;
    }

    public boolean isFirstTickReleased(int id) {
        return buttons.get(id).isReleased;
    }

    public void addFirstTickListener(int id, Listener listener) {
        buttons.get(id).addListener(listener);
    }

    public void removeFirstTickListener(int id, Listener listener) {
        buttons.get(id).removeListener(listener);
    }

    public void update() {
        updateMouseMove();
        for (Button b : buttons) b.update();
        scroll = Integer.compare(Mouse.getDWheel(), 0);
    }

    private void updateMouseMove() {
        int dx = Mouse.getDX();
        int dy = -Mouse.getDY();
        if (dx != 0 || dy != 0) {
            lastPosition.set(position);
            position.add(dx, dy);
            for (Listener listener : this.listeners) listener.listen();
        }
    }

    public void last() {
        scroll = 0;
    }

    private static class Button {

        public Button(int button) {
            this.button = button;
        }

        private final int button;

        public boolean isPress = false;
        public boolean isFirstTick = false;
        public boolean isReleased = false;

        private final List<Listener> listeners = new ArrayList<>();

        public void addListener(Listener listener) {
            this.listeners.add(listener);
        }

        public void removeListener(Listener listener) {
            this.listeners.remove(listener);
        }

        private void setFirstTick(boolean isFirstTick) {
            this.isFirstTick = isFirstTick;

            if (isFirstTick) for (Listener listener : listeners) listener.listen();
        }

        public void update() {
            boolean last = isPress;
            isPress = Mouse.isButtonDown(button);

            if (!last && isPress) setFirstTick(true);
            else if (last && !isPress) isReleased = true;
            else {
                setFirstTick(false);
                isReleased = false;
            }

        }

    }

}

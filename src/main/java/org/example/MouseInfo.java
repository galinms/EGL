package org.example;

import com.yellog.Listener;
import com.yellog.point.point2.Point2I;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

public class MouseInfo {

    public MouseInfo() {
        for (int i = 0; i < 2; i++) buttons.add(new Button(i));
    }

    public final Point2I position = new Point2I(0, 0);
    public int scroll = 0;

    private final List<Button> buttons = new ArrayList<>();

    public boolean isButtonPress(int id) {
        return buttons.get(id).isPress;
    }

    public boolean isFirstTick(int id) {
        return buttons.get(id).isFirstTick;
    }

    public void addFirstTickListener(int id, Listener listener) {
        buttons.get(id).addListener(listener);
    }

    public void update() {
        position.add(Mouse.getDX(), -Mouse.getDY());
        for (Button b : buttons) b.update();
        scroll = Integer.compare(Mouse.getDWheel(), 0);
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

        private final List<Listener> listeners = new ArrayList<>();

        public void addListener(Listener listener) {
            this.listeners.add(listener);
        }

        private void setFirstTick(boolean isFirstTick) {
            this.isFirstTick = isFirstTick;

            if (isFirstTick) for (Listener listener : listeners) listener.listen();
        }

        public void update() {
            boolean last = isPress;
            isPress = Mouse.isButtonDown(button);

            if (!isPress) {
                isFirstTick = false;
                return;
            }

            setFirstTick(!last);

        }

    }

}

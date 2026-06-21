package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;
import com.yellog.EGL.keyBind.KeyBind;
import com.yellog.EGL.keyBind.KeyBindBiSwitch;
import com.yellog.EGL.keyBind.KeyBindSwitch;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point3.Point3I;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.TrueTypeFont;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.lwjgl.opengl.GL11.GL_BLEND;
import static org.lwjgl.opengl.GL11.GL_QUADS;

public final class EGLHelper implements IKeyBind {

    private EGLHelper() {}

    public static final Settings settings = new Settings();

    public static final MouseInfo mouseInfo = new MouseInfo();
    public static final KeyboardInfo keyboardInfo = new KeyboardInfo();

    public static Core core = new rainbowCore();

    private final Map<KeyBind.Key, List<KeyBind>> globalKeyBinds = new HashMap<>();

    private static EGLHelper HELPER;

    public static void load() throws LWJGLException {
        Display.setDisplayMode(settings.mode);
        Display.create();
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();
        if (settings.enableTextures2D) {
            GL11.glEnable(GL11.GL_TEXTURE_2D);
            GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        }
        if (settings.enableBlend) {
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glBlendFunc(settings.blendFunc.getX(), settings.blendFunc.getY());

            EGL.font = new TrueTypeFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 12), false);

            GL11.glDisable(GL_BLEND);
        }
        GL11.glOrtho(0D, settings.mode.getWidth(), settings.mode.getHeight(), 0D, -1D, 1D);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);

        core.load();

        HELPER = new EGLHelper();
        keyboardInfo.addIKeyBind(HELPER);
    }

    public static void run() {
        while (!Display.isCloseRequested()) {
            GL11.glClear(settings.clearBit);
            if (settings.enableClearColor) EGL.glClearColor(settings.clearColor);
            if (settings.enableMouseUpdate) mouseInfo.update();

            keyboardInfo.update();

            if (!core.update()) break;

            if (settings.enableMouseUpdate) mouseInfo.last();
            Display.update();
            Display.sync(settings.fps);
        }
        Display.destroy();
    }

    static void enableBlend() {
        if (settings.enableBlend) GL11.glEnable(GL_BLEND);
    }

    static void disableBlend() {
        if (settings.enableBlend) GL11.glDisable(GL_BLEND);
    }

    public static void addGlobalKeyBind(KeyBind keyBind) {
        HELPER.addKeyBind(keyBind);
    }

    public static void removeGlobalKeyBind(KeyBind keyBind) {
        HELPER.removeKeyBind(keyBind);
    }

    public static Map<KeyBind.Key, List<KeyBind>> getGlobalKeyBinds() {
        return HELPER.getKeyBinds();
    }

    public void addKeyBind(KeyBind keyBind) {
        List<KeyBind> binds = globalKeyBinds.get(keyBind.key);
        if (binds == null) binds = new ArrayList<>();
        binds.add(keyBind);
        globalKeyBinds.put(keyBind.key, binds);
    }

    public void removeKeyBind(KeyBind keyBind) {
        List<KeyBind> binds = globalKeyBinds.get(keyBind.key);
        if (binds == null) return;
        binds.remove(keyBind);
    }

    public void updateKeyBind(int key, boolean state, List<KeyboardInfo.Key> keys) {
        for (KeyBind.Key k : globalKeyBinds.keySet()) {
            if (k.key == key) {
                if (k.delay.equals(0, 0)) {
                    for (KeyBind kb : globalKeyBinds.get(k)) if (k.state == state || kb instanceof KeyBindSwitch || kb instanceof KeyBindBiSwitch) kb.keyTyped(state);
                } else
                    for (KeyboardInfo.Key k2 : keys)
                        if (k2.key == key && k.delay.getX() <= k2.getDelay() && k2.getDelay() <= k.delay.getY())
                            for (KeyBind kb : globalKeyBinds.get(k)) kb.keyTyped(state);
            }
        }
    }

    public Map<KeyBind.Key, List<KeyBind>> getKeyBinds() {
        return Map.of();
    }

    public static final class rainbowCore implements Core {

        @Override
        public void load() {

        }

        @Override
        public void unload() {

        }

        int i = 0;

        double mx = settings.mode.getWidth() / 6d;
        int my = settings.mode.getHeight();
        // кожзгсф
        @Override
        public boolean update() {

            GL11.glBegin(GL_QUADS);

            List<Point3I> colors = List.of(
                    new Point3I(255, 0, 0),
                    new Point3I(255, 165, 0),
                    new Point3I(255, 255, 0),
                    new Point3I(0, 128, 0),
                    new Point3I(66, 170, 255),
                    new Point3I(0, 0, 255),
                    new Point3I(139, 0, 255)
            );


            int j = (int) (i / mx);
            drawQuad(new Point2D(i, 100), new Point2D(mx*(j + 1) - i, 100),
                    EGL.colorRange((i - j * mx) / mx, colors.get(j), colors.get(j+1)),
                    colors.get(j+1));

            drawQuad(new Point2D(mx*(j+1), 100), new Point2D(i - j*mx, 100),
                    colors.get(j+1),
                    EGL.colorRange((i - j * mx) / mx, colors.get(j+1), colors.get(j+2)));

            for (int i = 0; i < 6; i++)
                drawQuad(new Point2D(mx * i, 0), new Point2D(mx, 100), colors.get(i), colors.get(i + 1));

            GL11.glEnd();

            if (i >= mx*5 - 1) i = 0;
            else i++;

            return true;
        }

        private void drawQuad(Point2D position, Point2D size, Point3I color1, Point3I color2) {
            EGL.glColor3i(color1);
            EGL.glVertex2d(position);
            EGL.glVertex2dy(position, size);
            EGL.glColor3i(color2);
            EGL.glVertex2d(position, size);
            EGL.glVertex2dx(position, size);
        }

    }

}

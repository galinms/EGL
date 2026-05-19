package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;
import com.yellog.EGL.keyBind.KeyBind;
import com.yellog.EGL.keyBind.KeyBindBiSwitch;
import com.yellog.EGL.keyBind.KeyBindSwitch;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EGLHelper implements IKeyBind {

    private EGLHelper() {}

    public static final Settings settings = new Settings();

    public static final MouseInfo mouseInfo = new MouseInfo();
    public static final KeyboardInfo keyboardInfo = new KeyboardInfo();

    public static Core core = new CoreManager(new CoreManager.NullCore());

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
        }
        GL11.glOrtho(0D, settings.mode.getWidth(), settings.mode.getHeight(), 0D, -1D, 1D);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);

        core.load();

        HELPER = new EGLHelper();
        keyboardInfo.addIKeyBind(HELPER);
        keyboardInfo.addIKeyBind(core);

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

}

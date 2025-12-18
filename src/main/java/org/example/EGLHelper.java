package org.example;

import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.util.function.Supplier;

public final class EGLHelper {

    private EGLHelper() {}

    public static final Settings settings = new Settings();

    public static final MouseInfo mouseInfo = new MouseInfo();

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
    }

    public static void run(Supplier<Boolean> func) {
        while (!Display.isCloseRequested()) {
            GL11.glClear(settings.clearBit);
            if (settings.enableClearColor) EGL.glClearColor(settings.clearColor);
            if (settings.enableMouseUpdate) mouseInfo.update();

            if (!func.get()) break;

            if (settings.enableMouseUpdate) mouseInfo.last();
            Display.update();
            Display.sync(settings.fps);
        }
        Display.destroy();
    }

}

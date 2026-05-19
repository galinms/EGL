package com.yellog.EGL;

import com.yellog.point.point2.Point2P;
import com.yellog.point.point3.Point3F;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

public final class Settings {

    Settings() {}

    public boolean enableTextures2D = false;
    public boolean enableBlend = false;
    public boolean enableMouseUpdate = true;
    public boolean enableClearColor = false;
    public final Point2P<Integer, Integer> blendFunc = new Point2P<>(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
    public final Point3F clearColor = new Point3F(0, 0, 0);

    public DisplayMode mode = new DisplayMode(1024, 760);
    public int fps = 60;
    public int clearBit = GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT;

}

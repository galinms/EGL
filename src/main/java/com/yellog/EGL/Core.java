package com.yellog.EGL;

import com.yellog.point.point2.Point2I;

public interface Core {

    Point2I mouse = EGLHelper.mouseInfo.position;
    Point2I windowSize = new Point2I(EGLHelper.settings.mode.getWidth(), EGLHelper.settings.mode.getHeight());

    void load();
    void unload();
    boolean update();

}

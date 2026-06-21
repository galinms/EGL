package com.yellog.EGL.menus;

import com.yellog.EGL.EGLHelper;
import com.yellog.point.point2.Point2I;

public class EComponent {

    protected static final Point2I mouse = EGLHelper.mouseInfo.position;
    protected static final Point2I windowSize = new Point2I(EGLHelper.settings.mode.getWidth(), EGLHelper.settings.mode.getHeight());

    protected static final Point2I baseSize = new Point2I(100, 100);

    private final Point2I position = Point2I.point0(), size = new Point2I(baseSize);

    public EComponent(Point2I position, Point2I size) {
        this.position.set(position);
        this.size.set(size);
    }

    public EComponent() {}

    public void setPosition(Point2I position) {
        this.position.set(position);
    }

    public void setSize(Point2I size) {
        if (size.moreO(0, 0)) return;
        this.size.set(size);
    }

    public Point2I getPosition() {
        return new Point2I(position);
    }

    public Point2I getSize() {
        return new Point2I(size);
    }

    public boolean isInArea(Point2I point) {
        return point.isInAreaSum(position, size);
    }

    public void update() {}

    public void draw() {}

}

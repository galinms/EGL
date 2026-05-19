package com.yellog.EGL.menus;

import com.yellog.EGL.EGLHelper;
import com.yellog.EMouseEvent;
import com.yellog.EMouseListener;
import com.yellog.point.point2.Point2I;

public class EComponent {

    private static final Point2I baseSize = new Point2I(100, 100);

    private final Point2I position = Point2I.point0(), size = baseSize;

    public final EMouseListener keyListener = new EMouseListener();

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
        return this.position.moreA(point) && new Point2I(position).add(size).lessA(point);
    }

    public void update() {
        if (EGLHelper.mouseInfo.isFirstTick(0)) keyListener.mousePressed(new EMouseEvent(new Point2I(EGLHelper.mouseInfo.position), 0, System.currentTimeMillis(), EMouseEvent.Mode.PRESSED));
        if (EGLHelper.mouseInfo.isFirstTickReleased(0)) keyListener.mouseReleased(new EMouseEvent(new Point2I(EGLHelper.mouseInfo.position), 0, System.currentTimeMillis(), EMouseEvent.Mode.RELEASED));

        if (EGLHelper.mouseInfo.position.equals(EGLHelper.mouseInfo.lastPosition)) return;

        if (isInArea(EGLHelper.mouseInfo.position) && !isInArea(EGLHelper.mouseInfo.lastPosition)) keyListener.mouseEntered(new EMouseEvent(new Point2I(EGLHelper.mouseInfo.position), -1, System.currentTimeMillis(), EMouseEvent.Mode.ENTERED));
        else if (!isInArea(EGLHelper.mouseInfo.position) && isInArea(EGLHelper.mouseInfo.lastPosition)) keyListener.mouseEntered(new EMouseEvent(new Point2I(EGLHelper.mouseInfo.position), -1, System.currentTimeMillis(), EMouseEvent.Mode.EXITED));

    }
    public void draw() {}

}

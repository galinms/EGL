package com.yellog.EGL.menus.animation;

import com.yellog.EGL.menus.IAnimated;
import com.yellog.point.point2.Point2D;

public class Animation {

    private final Point2D dp = Point2D.point0();
    private final Point2D ds = Point2D.point0();

    private final Point2D fp = Point2D.point0();
    private final Point2D fs = Point2D.point0();

    private int restTime = 0;

    protected Animation() {}

    protected Animation(Animation animation) {
        this.dp.set(animation.dp);
        this.ds.set(animation.ds);
        this.fp.set(animation.fp);
        this.fs.set(animation.fs);
        this.restTime = animation.restTime;
    }

    public Animation(Point2D deltaPosition, Point2D deltaSize, Point2D fPosition, Point2D fSize, int restTime) {
        this.restTime = Math.max(restTime, 1);

        this.dp.set(deltaPosition);
        this.dp.div(restTime);
        this.ds.set(deltaSize);
        this.ds.div(restTime);

        this.fp.set(fPosition);
        this.fs.set(fSize);
    }

    public boolean isReady() {
        return restTime > 0;
    }

    public void apply(IAnimated animated) {
        if (restTime > 0) {
            animated.getAPosition().add(dp);
            animated.getASize().add(ds);
            restTime--;
            return;
        }
        finalApply(animated);
    }

    public void finalApply(IAnimated animated) {
        animated.getAPosition().set(fp);
        animated.getASize().set(fs);
    }

    @Override
    public String toString() {
        return "Animation{" +
                "dp=" + dp +
                ", ds=" + ds +
                ", fp=" + fp +
                ", fs=" + fs +
                ", restTime=" + restTime +
                '}';
    }
}

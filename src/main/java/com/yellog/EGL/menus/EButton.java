package com.yellog.EGL.menus;

import com.yellog.EGL.EGL;
import com.yellog.EGL.EGLHelper;
import com.yellog.EGL.menus.animation.Animation;
import com.yellog.EGL.menus.animation.AnimationManager;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2I;
import org.newdawn.slick.Color;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EButton extends EComponent implements IAnimated {

    private final Point2D drawPosition = Point2D.point0();
    private final Point2D drawSize = new Point2D(baseSize.getX(), baseSize.getY());

    public final int id;

    private final IButtonListener listener;

    private final AnimationManager animationManager = new AnimationManager();

    private final List<String> text = new ArrayList<>();

    public EButton(Point2D position, Point2D size, int id, IButtonListener listener) {
        super(new Point2I(position.getX().intValue(), position.getY().intValue()), new Point2I(size.getX().intValue(), size.getY().intValue()));
        this.id = id;

        this.drawPosition.set(position);
        this.drawSize.set(size);

        this.listener = listener;

        Point2D upPosition = new Point2D(position).sub(5);
        Point2D upSize = new Point2D(size).add(10);

        Point2D downPosition = new Point2D(position).add(5);
        Point2D downSize = new Point2D(size).sub(10);

        animationManager.addAnimation(new Animation(new Point2D(-5, -5), new Point2D(10, 10), upPosition, upSize, 5));
        animationManager.addAnimation(new Animation(new Point2D(-5, -5), new Point2D(10, 10), position, size, 5));
        animationManager.addAnimation(new Animation(new Point2D(-10, -10), new Point2D(20, 20), upPosition, upSize, 5));
        animationManager.addAnimation(new Animation(new Point2D(5, 5), new Point2D(-10, -10), position, size, 5));
        animationManager.addAnimation(new Animation(new Point2D(10, 10), new Point2D(-20, -20), downPosition, downSize, 5));
    }

    public EButton(int id, IButtonListener listener) {
        super();
        this.id = id;

        this.listener = listener;
    }

    @Override
    public void draw() {
        EGL.drawQuadFilledSum(drawPosition, drawSize);
        Point2I pos = getPosition().add(getSize().div(2));
        EGL.drawStringCenter(pos.getX(), pos.getY(), text, Color.blue);
    }


    private boolean isIn = false;
    private boolean isDown = false;

    private void upM() {
        if (!isDown) animationManager.setCurrentAnimation(0);
    }

    private void upB() {
        if (isIn) animationManager.setCurrentAnimation(2);
        else animationManager.setCurrentAnimation(1);
    }

    private void downM() {
        if (!isDown) animationManager.setCurrentAnimation(3);
    }

    private void downB() {
        if (isIn) animationManager.setCurrentAnimation(4);
        else animationManager.setCurrentAnimation(3);
    }

    public void setText(String text) {
        this.text.clear();
        this.text.addAll(Arrays.asList(text.split("\n")));
    }

    @Override
    public void update() {
        animationManager.apply(this);
        boolean b = isInArea(mouse);
        if (b && !isIn) {
            upM();
            isIn = true;
        }
        else if (!b && isIn) {
            downM();
            isIn = false;
        }

        if (b && EGLHelper.mouseInfo.isFirstTick(0)) {
            downB();
            isDown = true;
            listener.buttonDown(id);
        }
        if (isDown && !EGLHelper.mouseInfo.isButtonPress(0)) {
            upB();
            isDown = false;
            listener.buttonUp(id);
        }
    }

    @Override
    public Point2D getAPosition() {
        return drawPosition;
    }

    @Override
    public Point2D getASize() {
        return drawSize;
    }

}

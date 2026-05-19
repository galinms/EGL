package com.yellog.EGL.menus;

import com.yellog.point.point2.Point2I;

public class ELabel extends EComponent {

    private String text;

    private Alignment horizontalTextAlignment = Alignment.CENTER, verticalTextAlignment = Alignment.CENTER;

    public ELabel(Point2I position, Point2I size, String text) {
        super(position, size);
        this.text = text;
    }

    public ELabel(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        if (text == null) text = "";
        this.text = text;
    }

    public Alignment getHorizontalTextAlignment() {
        return horizontalTextAlignment;
    }

    public void setHorizontalTextAlignment(Alignment horizontalTextAlignment) {
        this.horizontalTextAlignment = horizontalTextAlignment;
    }

    public Alignment getVerticalTextAlignment() {
        return verticalTextAlignment;
    }

    public void setVerticalTextAlignment(Alignment verticalTextAlignment) {
        this.verticalTextAlignment = verticalTextAlignment;
    }

    @Override
    public void draw() {

    }

    public enum Alignment {

        LEFT, RIGHT, CENTER, UP, DOWN

    }

}

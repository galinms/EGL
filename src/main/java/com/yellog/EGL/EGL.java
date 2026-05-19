package com.yellog.EGL;

import com.yellog.point.point2.Point2;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2F;
import com.yellog.point.point2.Point2I;
import com.yellog.point.point3.Point3;
import com.yellog.point.point3.Point3D;
import com.yellog.point.point3.Point3F;
import com.yellog.point.point3.Point3I;
import org.lwjgl.opengl.GL11;

public final class EGL {

    private EGL() {}

    public static void glVertex2i(Point2I point) {
        GL11.glVertex2i(point.getX(), point.getY());
    }

    public static void glVertex2i(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2ix(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2iy(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2i(Point2<Integer> point) {
        glVertex2i((Point2I) point);
    }

    public static void glVertex2i(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2i((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2ix(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2ix((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2iy(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2iy((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2d(Point2D point) {
        GL11.glVertex2d(point.getX(), point.getY());
    }

    public static void glVertex2d(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2dx(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2dy(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2d(Point2<Double> point) {
        glVertex2d((Point2D) point);
    }

    public static void glVertex2d(Point2<Double> point1, Point2<Double> point2) {
        glVertex2d((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2dx(Point2<Double> point1, Point2<Double> point2) {
        glVertex2dx((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2dy(Point2<Double> point1, Point2<Double> point2) {
        glVertex2dy((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2f(Point2F point) {
        GL11.glVertex2f(point.getX(), point.getY());
    }

    public static void glVertex2f(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2fx(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2fy(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2f(Point2<Float> point) {
        glVertex2f((Point2F) point);
    }

    public static void glVertex2f(Point2<Float> point1, Point2<Float> point2) {
        glVertex2f((Point2F) point1, (Point2F) point2);
    }

    public static void glVertex2fx(Point2<Float> point1, Point2<Float> point2) {
        glVertex2fx((Point2F) point1, (Point2F) point2);
    }

    public static void glVertex2fy(Point2<Float> point1, Point2<Float> point2) {
        glVertex2fy((Point2F) point1, (Point2F) point2);
    }

    public static void glColor3d(Point3D point) {
        GL11.glColor3d(point.getX() / 255d, point.getY() / 255d, point.getZ() / 255d);
    }

    public static void glColor3d(Point3<Double> point) {
        glColor3d((Point3D) point);
    }

    public static void glColor3i(Point3I point) {
        GL11.glColor3d(point.getX() / 255d, point.getY() / 255d, point.getZ() / 255d);
    }

    public static void glColor3i(Point3<Integer> point) {
        glColor3i((Point3I) point);
    }

    public static void glColor3i(int r, int g, int b) {
        GL11.glColor3d(r / 255d, g / 255d, b / 255d);
    }

    public static void glTranslated(Point2D point) {
        GL11.glTranslated(point.getX(), point.getY(), 0);
    }

    public static void glTranslated(Point2I point) {
        GL11.glTranslated(point.getX(), point.getY(), 0);
    }

    public static void glTranslated(Point2<Double> point) {
        glTranslated((Point2D) point);
    }

    public static void glTranslated(Point3I point) {
        GL11.glTranslated(point.getX(), point.getY(), point.getZ());
    }

    public static void glTranslated(Point3<Integer> point) {
        glTranslated((Point3I) point);
    }

    public static void glTexCoord2d(Point2I point) {
        GL11.glTexCoord2d(point.getX(), point.getY());
    }

    public static void glTexCoord2d(Point2<Integer> point) {
        glTexCoord2d((Point2I) point);
    }

    public static void glClearColor(Point3F point) {
        GL11.glClearColor(point.getX()/255, point.getY()/255, point.getZ()/255, 1);
    }

    public static void glClearColor(Point3I point) {
        GL11.glClearColor(point.getX()/255f, point.getY()/255f, point.getZ()/255f, 1);
    }

    public static void drawQuadFilled(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_QUADS);
        glVertex2i(point1);
        glVertex2i(new Point2I(point1).setX(point2));
        glVertex2i(point2);
        glVertex2i(new Point2I(point1).setY(point2));
        GL11.glEnd();
    }

    public static void drawQuadFilled(Point2I point) {
        drawQuadFilled(Point2I.point0(), point);
    }

    public static void drawQuad(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_LINES);
        glVertex2i(point1);
        glVertex2i(new Point2I(point1).setY(point2));

        glVertex2i(new Point2I(point1).setY(point2));
        glVertex2i(point2);

        glVertex2i(point2);
        glVertex2i(new Point2I(point1).setX(point2));

        glVertex2i(new Point2I(point1).setX(point2));
        glVertex2i(point1);

        GL11.glEnd();
    }

    public static void drawQuad(Point2I point) {
        drawQuad(Point2I.point0(), point);
    }

    public static void drawTexture(Point2I cord, Point2D cord2, Point2I size, Point2D size2, Texture texture) {
        texture.bind();
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBegin(7);

        GL11.glTexCoord2d(cord2.getX(), cord2.getY());
        GL11.glVertex2d(cord.getX(), cord.getY());

        GL11.glTexCoord2d(cord2.getX() + size2.getX(), cord2.getY());
        GL11.glVertex2d(cord.getX() + size.getX(), cord.getY());

        GL11.glTexCoord2d(cord2.getX() + size2.getX(), cord2.getY() + size2.getY());
        GL11.glVertex2d(cord.getX() + size.getX(), cord.getY() + size.getY());

        GL11.glTexCoord2d(cord2.getX(), cord2.getY() + size2.getY());
        GL11.glVertex2d(cord.getX(), cord.getY() + size.getY());

        GL11.glEnd();
        GL11.glDisable(GL11.GL_BLEND);
    }

    public static void drawTexture(Point2I cord, Point2I cord2, Point2I size, Point2I size2, Texture texture) {
        double width = texture.texture.getTextureWidth(), height = texture.texture.getTextureHeight();
        drawTexture(cord, new Point2D(cord2.getX(), cord2.getY()).div(width, height), size, new Point2D(size2.getX(), size2.getY()).div(width, height), texture);
    }

    public static void drawTexture(Point2I cord, Point2I cord2, Point2I size, Texture texture) {
        drawTexture(cord, cord2, size, size, texture);
    }

    public static void drawTexture(Point2I cord, Point2I size, Texture texture) {
        drawTexture(cord, Point2I.point0(), size, texture);
    }

}

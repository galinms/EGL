package com.yellog.EGL;

import com.yellog.Utils;
import com.yellog.point.point2.Point2;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2F;
import com.yellog.point.point2.Point2I;
import com.yellog.point.point3.Point3;
import com.yellog.point.point3.Point3D;
import com.yellog.point.point3.Point3F;
import com.yellog.point.point3.Point3I;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.Color;
import org.newdawn.slick.Font;

import java.util.List;

public final class EGL {

    public static Font font;

    private EGL() {}

    public static Point3I colorRange(double a, Point3I color1, Point3I color2) {
        return new Point3I((int) Utils.range(a, new Point2D(color1.getX(), color2.getX())), (int) Utils.range(a, new Point2D(color1.getY(), color2.getY())), (int) Utils.range(a, new Point2D(color1.getZ(), color2.getZ())));
    }

    public static float[] getRGBA(int color) {
        return new float[]{getR(color) / 255f, getG(color) / 255f, getB(color) / 255f, getA(color)/ 255f};
    }

    public static Point3I getRGB(int color) {
        return new Point3I(getR(color), getG(color), getB(color));
    }

    public static int getR(int color) {
        return (color >> 16) & 0xFF;
    }

    public static int getG(int color) {
        return (color >> 8) & 0xFF;
    }

    public static int getB(int color) {
        return color & 0xFF;
    }

    public static int getA(int color) {
        return (color >> 24) & 0xFF;
    }

    public static void glVertex2(Point2I point) {
        GL11.glVertex2i(point.getX(), point.getY());
    }

    public static void glVertex2(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2x(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2y(Point2I point1, Point2I point2) {
        GL11.glVertex2i(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2i(Point2<Integer> point) {
        glVertex2((Point2I) point);
    }

    public static void glVertex2i(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2ix(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2x((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2iy(Point2<Integer> point1, Point2<Integer> point2) {
        glVertex2y((Point2I) point1, (Point2I) point2);
    }

    public static void glVertex2(Point2D point) {
        GL11.glVertex2d(point.getX(), point.getY());
    }

    public static void glVertex2(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2x(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2y(Point2D point1, Point2D point2) {
        GL11.glVertex2d(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2d(Point2<Double> point) {
        glVertex2((Point2D) point);
    }

    public static void glVertex2d(Point2<Double> point1, Point2<Double> point2) {
        glVertex2((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2dx(Point2<Double> point1, Point2<Double> point2) {
        glVertex2x((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2dy(Point2<Double> point1, Point2<Double> point2) {
        glVertex2y((Point2D) point1, (Point2D) point2);
    }

    public static void glVertex2(Point2F point) {
        GL11.glVertex2f(point.getX(), point.getY());
    }

    public static void glVertex2(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2x(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glVertex2y(Point2F point1, Point2F point2) {
        GL11.glVertex2f(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glVertex2f(Point2<Float> point) {
        glVertex2((Point2F) point);
    }

    public static void glVertex2f(Point2<Float> point1, Point2<Float> point2) {
        glVertex2((Point2F) point1, (Point2F) point2);
    }

    public static void glVertex2fx(Point2<Float> point1, Point2<Float> point2) {
        glVertex2x((Point2F) point1, (Point2F) point2);
    }

    public static void glVertex2fy(Point2<Float> point1, Point2<Float> point2) {
        glVertex2y((Point2F) point1, (Point2F) point2);
    }

    public static void glColor3(Point3D point) {
        GL11.glColor3d(point.getX() / 255d, point.getY() / 255d, point.getZ() / 255d);
    }

    public static void glColor3d(Point3<Double> point) {
        glColor3((Point3D) point);
    }

    public static void glColor3(Point3I point) {
        GL11.glColor3d(point.getX() / 255d, point.getY() / 255d, point.getZ() / 255d);
    }

    public static void glColor3i(Point3<Integer> point) {
        glColor3((Point3I) point);
    }

    public static void glColor3(int r, int g, int b) {
        GL11.glColor3d(r / 255d, g / 255d, b / 255d);
    }

    public static void glColor3(double r, double g, double b) {
        GL11.glColor3d(r / 255d, g / 255d, b / 255d);
    }

    public static void glColor3(float r, float g, float b) {
        GL11.glColor3d(r / 255d, g / 255d, b / 255d);
    }

    public static void glColor3(byte r, byte g, byte b) {
        GL11.glColor3d(r / 255d, g / 255d, b / 255d);
    }

    public static void glColor4(int r, int g, int b, int a) {
        GL11.glColor4d(r / 255d, g / 255d, b / 255d, a / 255d);
    }

    public static void glColor4(double r, double g, double b, double a) {
        GL11.glColor4d(r / 255d, g / 255d, b / 255d, a / 255d);
    }

    public static void glColor4(float r, float g, float b, float a) {
        GL11.glColor4d(r / 255d, g / 255d, b / 255d, a / 255d);
    }

    public static void glColor4(byte r, byte g, byte b, byte a) {
        GL11.glColor4d(r / 255d, g / 255d, b / 255d, a / 255d);
    }

    public static void glTranslate(Point2D point) {
        GL11.glTranslated(point.getX(), point.getY(), 0);
    }

    public static void glTranslated(Point2<Double> point) {
        glTranslate((Point2D) point);
    }

    public static void glTranslate(Point2I point) {
        GL11.glTranslated(point.getX(), point.getY(), 0);
    }

    public static void glTranslatei(Point2<Integer> point) {
        glTranslate((Point2I) point);
    }

    public static void glTranslate(Point3I point) {
        GL11.glTranslated(point.getX(), point.getY(), point.getZ());
    }

    public static void glTranslatei(Point3<Integer> point) {
        glTranslate((Point3I) point);
    }

    public static void glTexCoord2(Point2I point) {
        GL11.glTexCoord2d(point.getX(), point.getY());
    }

    public static void glTexCoord2i(Point2<Integer> point) {
        glTexCoord2((Point2I) point);
    }

    public static void glTexCoord2(Point2I point1, Point2I point2) {
        GL11.glTexCoord2d(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glTexCoord2i(Point2<Integer> point1, Point2<Integer> point2) {
        glTexCoord2((Point2I) point1, (Point2I) point2);
    }

    public static void glTexCoord2x(Point2I point1, Point2I point2) {
        GL11.glTexCoord2d(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glTexCoord2ix(Point2<Integer> point1, Point2<Integer> point2) {
        glTexCoord2x((Point2I) point1, (Point2I) point2);
    }

    public static void glTexCoord2y(Point2I point1, Point2I point2) {
        GL11.glTexCoord2d(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glTexCoord2iy(Point2<Integer> point1, Point2<Integer> point2) {
        glTexCoord2y((Point2I) point1, (Point2I) point2);
    }

    public static void glTexCoord2(Point2D point) {
        GL11.glTexCoord2d(point.getX(), point.getY());
    }

    public static void glTexCoord2d(Point2<Double> point) {
        glTexCoord2((Point2D) point);
    }

    public static void glTexCoord2(Point2D point1, Point2D point2) {
        GL11.glTexCoord2d(point1.getX() + point2.getX(), point1.getY() + point2.getY());
    }

    public static void glTexCoord2d(Point2<Double> point1, Point2<Double> point2) {
        glTexCoord2((Point2D) point1, (Point2D) point2);
    }

    public static void glTexCoord2x(Point2D point1, Point2D point2) {
        GL11.glTexCoord2d(point1.getX() + point2.getX(), point1.getY());
    }

    public static void glTexCoord2dx(Point2<Double> point1, Point2<Double> point2) {
        glTexCoord2x((Point2D) point1, (Point2D) point2);
    }

    public static void glTexCoord2y(Point2D point1, Point2D point2) {
        GL11.glTexCoord2d(point1.getX(), point1.getY() + point2.getY());
    }

    public static void glTexCoord2dy(Point2<Double> point1, Point2<Double> point2) {
        glTexCoord2((Point2D) point1, (Point2D) point2);
    }

    public static void glClearColor(Point3F point) {
        GL11.glClearColor(point.getX()/255, point.getY()/255, point.getZ()/255, 1);
    }

    public static void glClearColor(Point3I point) {
        GL11.glClearColor(point.getX()/255f, point.getY()/255f, point.getZ()/255f, 1);
    }

    public static void drawString(int x, int y, String str, int color) {
        EGLHelper.enableBlend();
        font.drawString(x, y, str, new Color(color));
        EGLHelper.disableBlend();
    }

    public static void drawStringCenter(int x, int y, String str, int color) {
        EGLHelper.enableBlend();
        font.drawString(x - font.getWidth(str), y - font.getHeight(str), str, new Color(color));
        EGLHelper.disableBlend();
    }

    public static void drawStringCenter(int x, int y, String str, Color color) {
        EGLHelper.enableBlend();
        font.drawString(x - font.getWidth(str)/2f, y - font.getHeight(str)/2f, str, color);
        glColor3(128, 128, 128);
        EGLHelper.disableBlend();
    }

    public static void drawStringCenter(int x, int y, List<String> str, Color color) {
        int size = str.size();

        float height = 5*(size-1);
        int h = 0;

        for (String s : str) height += font.getHeight(s);

        height /= 2f;

        EGLHelper.enableBlend();
        for (String s : str) {
            font.drawString(x - font.getWidth(s)/2f, y - height + h, s, color);
            h += font.getHeight(s) + 5;
        }
        glColor3(128, 128, 128);
        EGLHelper.disableBlend();
    }

    public static void drawString(int x, int y, String str) {
        drawString(x, y, str, 0x00FFFFFF);
    }

    public static void drawStringCenter(int x, int y, String str) {
        drawStringCenter(x, y, str, 0x00FFFFFF);
    }

    public static void drawString(Point2I position, String str) {
        drawString(position.getX(), position.getY(), str);
    }

    public static void drawStringCenter(Point2I position, String str) {
        drawStringCenter(position.getX(), position.getY(), str);
    }

    public static void drawQuadFilled(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_QUADS);
        glVertex2i(point1);
        GL11.glVertex2i(point2.getX(), point1.getY());
        glVertex2i(point2);
        GL11.glVertex2i(point1.getX(), point2.getY());
        GL11.glEnd();
    }

    public static void drawQuadFilledSum(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_QUADS);
        glVertex2i(point1);
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY());
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY() + point2.getY());
        GL11.glVertex2i(point1.getX(), point1.getY() + point2.getY());
        GL11.glEnd();
    }

    public static void drawQuadFilledSum(Point2D point1, Point2D point2) {
        GL11.glBegin(GL11.GL_QUADS);
        glVertex2d(point1);
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY());
        GL11.glVertex2d(point1.getX() + point2.getX(), point1.getY() + point2.getY());
        GL11.glVertex2d(point1.getX(), point1.getY() + point2.getY());
        GL11.glEnd();
    }

    public static void drawQuadFilled(Point2I point) {
        drawQuadFilled(Point2I.point0(), point);
    }

    public static void drawQuad(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_LINES);
        glVertex2(point1);
        GL11.glVertex2i(point1.getX(), point2.getY());

        GL11.glVertex2i(point1.getX(), point2.getY());
        glVertex2(point2);

        glVertex2(point2);
        GL11.glVertex2i(point2.getX(), point1.getY());

        GL11.glVertex2i(point2.getX(), point1.getY());
        glVertex2(point1);

        GL11.glEnd();
    }

    public static void drawQuadSum(Point2I point1, Point2I point2) {
        GL11.glBegin(GL11.GL_LINES);
        glVertex2(point1);
        GL11.glVertex2i(point1.getX(), point1.getY() + point2.getY());

        GL11.glVertex2i(point1.getX(), point1.getY() + point2.getY());
        glVertex2(point2);

        glVertex2(point2);
        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY());

        GL11.glVertex2i(point1.getX() + point2.getX(), point1.getY());
        glVertex2(point1);

        GL11.glEnd();
    }

    public static void drawQuad(Point2I point) {
        drawQuad(Point2I.point0(), point);
    }

    public static void drawTexture(Point2I cord, Point2D cord2, Point2I size, Point2D size2, Texture texture) {
        texture.bind();
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBegin(7);

        glTexCoord2(cord2);
        glVertex2(cord);

        glTexCoord2x(cord2, size2);
        glVertex2x(cord, size);

        glTexCoord2(cord2, size2);
        glVertex2(cord, size);

        glTexCoord2y(cord2, size2);
        glVertex2y(cord, size);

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

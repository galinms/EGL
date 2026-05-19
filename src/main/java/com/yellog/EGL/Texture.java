package com.yellog.EGL;

import com.yellog.EFiles;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2I;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.TextureLoader;

import java.io.IOException;
import java.util.Objects;

public class Texture {

    public final org.newdawn.slick.opengl.Texture texture;

    public final Region baseRegion;

    public Texture(String path, String name) {
        this(path + "\\" + name);
    }

    public Texture(String both) {
        try {
            this.texture = TextureLoader.getTexture("PNG", EFiles.getProjectFileAsStream(both));
            this.baseRegion = new Region(Point2I.point0(), new Point2I(texture.getImageWidth(), texture.getImageHeight()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void bind() {
        texture.bind();
    }

    public void draw(Region region) {
        GL11.glPushMatrix();
        EGL.glTranslated(region.drawPosition);
        if (region.angel != 0) {
            EGL.glTranslated(region.start);
            GL11.glRotated(region.angel, 0, 0, 1);
        }
        EGL.drawTexture(Point2I.point0(), region.texturePosition, region.size, region.size, this);
        GL11.glPopMatrix();
    }

    public void draw() {
        draw(baseRegion);
    }

    public static final class Region {

        private final Point2I drawPosition;
        private final Point2I texturePosition;
        private final Point2I size;
        private final int angel;

        private final Point2D start;

        public Region(Point2I drawPosition, Point2I texturePosition, Point2I size, int angel) {
            this.drawPosition = new Point2I(drawPosition);
            this.texturePosition = new Point2I(texturePosition);
            this.size = new Point2I(size);
            this.angel = angel % 360;

            double d = Math.min(size.getY()/2d, size.getX()/2d);

            double radius = d * Math.sqrt(2);

            start = new Point2D(d + radius * Math.sin(Math.toRadians(angel + 45)), d + radius * Math.cos(Math.toRadians(angel + 45)));

        }

        public Region(Point2I drawPosition, Point2I texturePosition, Point2I size) {
            this(drawPosition, texturePosition, size, 0);
            }

        public Region(Point2I texturePosition, Point2I size) {
            this(Point2I.point0(), texturePosition, size);
        }

        public Point2I drawPosition() {
            return drawPosition;
        }

        public Point2I texturePosition() {
            return texturePosition;
        }

        public Point2I size() {
            return size;
        }

        public int angel() {
            return angel;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (Region) obj;
            return Objects.equals(this.drawPosition, that.drawPosition) &&
                    Objects.equals(this.texturePosition, that.texturePosition) &&
                    Objects.equals(this.size, that.size) &&
                    this.angel == that.angel;
        }

        @Override
        public int hashCode() {
            return Objects.hash(drawPosition, texturePosition, size, angel);
        }

        @Override
        public String toString() {
            return "Region[" +
                    "drawPosition=" + drawPosition + ", " +
                    "texturePosition=" + texturePosition + ", " +
                    "size=" + size + ", " +
                    "angel=" + angel + ']';
        }

    }

}

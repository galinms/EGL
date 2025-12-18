package org.example;

import com.yellog.EFiles;
import com.yellog.point.point2.Point2I;
import org.newdawn.slick.opengl.TextureLoader;

import java.io.IOException;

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
        EGL.drawTexture(region.drawPosition, region.texturePosition, region.size, region.size, this);
    }

    public void draw() {
        draw(baseRegion);
    }

    public record Region(Point2I drawPosition, Point2I texturePosition, Point2I size) {

            public Region(Point2I drawPosition, Point2I texturePosition, Point2I size) {
                this.drawPosition = new Point2I(drawPosition);
                this.texturePosition = new Point2I(texturePosition);
                this.size = new Point2I(size);
            }

        public Region(Point2I texturePosition, Point2I size) {
            this(Point2I.point0(), texturePosition, size);
        }
    }

}

package image;

import javafx.scene.paint.Color;

public abstract class RasterImage implements Image {
    protected int width;
    protected int height;

    public RasterImage(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public RasterImage(Color[][] pixels) {
        util.Matrices.requiresNonNull(pixels);
        util.Matrices.requiresNonZeroDimensions(pixels);
        util.Matrices.requiresRectangularMatrix(pixels);
        this.width = util.Matrices.getRowCount(pixels);
        this.height = util.Matrices.getColumnCount(pixels);
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    protected void setWidth(int width) {
        this.width = width;
    }

    protected void setHeight(int height) {
        this.height = height;
    }

    public abstract void initializeRepresentation();

    public abstract void setPixelsColor(Color[][] pixels);

    public abstract Color getPixelColor(int x, int y);
}
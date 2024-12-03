package image;

import javafx.scene.paint.Color;

public class BruteRasterImage implements Image {
    private Color[][] pixels;
    private int width;
    private int height;

    public BruteRasterImage(Color color, int width, int height) {
        this.width = width;
        this.height = height;
        initializeRepresentation();
        setPixelsColor(color);
    }
    public BruteRasterImage(Color[][] colors) {
        util.Matrices.requiresNonNull(colors);
        util.Matrices.requiresNonZeroDimensions(colors);
        util.Matrices.requiresRectangularMatrix(colors);
        this.width = util.Matrices.getRowCount(colors);
        this.height = util.Matrices.getColumnCount(colors);
        initializeRepresentation();
        setPixelsColor(colors);
    }
    public void initializeRepresentation() {
        pixels = new Color[getWidth()][getHeight()];
    }

    private void setPixelsColor(Color[][] pixels) {
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                setPixelsColor(pixels[x][y],x,y);
            }
        }
    }

    private void setPixelsColor(Color color, int x, int y) {
        pixels[x][y] = color;
    }

    private void setPixelsColor(Color color) {
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                setPixelsColor(color, x, y);
            }
        }
    }
    @Override
    public Color getPixelColor(int x, int y) {
        return pixels[x][y];
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }


    public void setWidth(int width){
        this.width = width;
        this.height = height;
    }
    public void setHeight(int height){
        this.height = height;
        this.width = width;
    }
}

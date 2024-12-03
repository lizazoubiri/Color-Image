package image;

import javafx.scene.paint.Color;

public class BruteRasterImage extends RasterImage {
    private Color[][] pixels;

    public BruteRasterImage(Color color, int width, int height) {
        super(width, height);
        initializeRepresentation();
        setPixelsColor(color);
    }

    public BruteRasterImage(Color[][] colors) {
        super(colors);
        initializeRepresentation();
        setPixelsColor(colors);
    }

    @Override
    public void initializeRepresentation() {
        pixels = new Color[width][height];
    }

    @Override
    public void setPixelsColor(Color[][] colors) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(colors[x][y], x, y);
            }
        }
    }

    private void setPixelsColor(Color color, int x, int y) {
        pixels[x][y] = color;
    }

    @Override
    public Color getPixelColor(int x, int y) {
        return pixels[x][y];
    }

    public void setPixelsColor(Color color) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(color, x, y);
            }
        }
    }
}
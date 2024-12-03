package image;

import javafx.scene.paint.Color;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

public class SparseRasterImage extends RasterImage {
    private Map<Point, Color> pixelColors;

    public SparseRasterImage(Color color, int width, int height) {
        super(width, height);
        initializeRepresentation();
        setPixelsColor(color);
    }

    public SparseRasterImage(Color[][] pixels) {
        super(pixels);
        initializeRepresentation();
        setPixelsColor(pixels);
    }

    @Override
    public void initializeRepresentation() {
        pixelColors = new HashMap<>();
    }

    public void setPixelColor(Color color, int x, int y) {
        Point point = new Point(x, y);
        pixelColors.put(point, color);
    }

    @Override
    public Color getPixelColor(int x, int y) {
        Point point = new Point(x, y);
        return pixelColors.getOrDefault(point, Color.WHITE); // Retourne une couleur par défaut si le pixel n'existe pas
    }

    public void setPixelsColor(Color[][] pixels) {
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                setPixelColor(pixels[x][y], x, y);
            }
        }
    }

    private void setPixelsColor(Color color) {
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                setPixelColor(color, x, y);
            }
        }
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    protected void setWidth(int width) {
        this.width = width;
    }

    @Override
    protected void setHeight(int height) {
        this.height = height;
    }
}

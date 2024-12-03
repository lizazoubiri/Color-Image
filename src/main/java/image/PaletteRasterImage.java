package image;

import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class PaletteRasterImage extends RasterImage {
    private List<Color> palette;
    private int[][] pixels;

    public PaletteRasterImage(Color color, int width, int height) {
        super(width, height);
        initializeRepresentation();
        setPixelsColor(color);
    }

    public PaletteRasterImage(Color[][] pixels) {
        super(pixels);
        initializeRepresentation();
        setPixelsColor(pixels);
    }

    @Override
    public void initializeRepresentation() {
        palette = new ArrayList<>();
        pixels = new int[width][height];
    }

    @Override
    public void setPixelsColor(Color[][] pixels) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(x, y, pixels[x][y]);
            }
        }
    }

    private void setPixelsColor(int x, int y, Color color) {
        if (!palette.contains(color)) palette.add(color);
        pixels[x][y] = palette.indexOf(color);
    }

    @Override
    public Color getPixelColor(int x, int y) {
        return palette.get(pixels[x][y]);
    }

    public void setPixelsColor(Color color) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(x, y, color);
            }
        }
    }
}
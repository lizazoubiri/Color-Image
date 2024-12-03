package image;

import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class PaletteRasterImage implements Image {
    private List<Color> palette;
    private int[][] pixels;
    private int width;
    private int height;

    public PaletteRasterImage(Color color, int width, int height) {
        this.width = width;
        this.height = height;
        initializeRepresentation();
        setPixelsColor(color);
    }

    public PaletteRasterImage(Color[][] pixels) {
        util.Matrices.requiresNonNull(pixels);
        util.Matrices.requiresNonZeroDimensions(pixels);
        util.Matrices.requiresRectangularMatrix(pixels);
        this.width = util.Matrices.getRowCount(pixels);
        this.height = util.Matrices.getColumnCount(pixels);
        initializeRepresentation();
        setPixelsColor(pixels);
    }

    public void initializeRepresentation(){
         palette = new ArrayList<>();
         pixels = new int[width][height];
    }

    public void setPixelsColor(int x, int y, Color color){
        if(!palette.contains(color)) palette.add(color);
        pixels[x][y] = palette.indexOf(color);
    }

    @Override
    public Color getPixelColor(int x, int y) {
        return palette.get(pixels[x][y]);
    }

    public void setPixelsColor(Color[][] pixels) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(x, y, pixels[x][y]);
            }
        }
    }

    public void setPixelsColor(Color color){
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                setPixelsColor(x, y, color);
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

    protected void setWidth(int width){
        this.width = width;
    }
    protected void setHeight(int height){
        this.height = height;
    }


}



public class Cube extends ThreeDimensionalShape {

    private int sideLength;

    public Cube(int sideLength) {
        super("Cube");
        this.sideLength = sideLength;
    }

    
    public int calculateSurfaceArea() {
        return 6 * sideLength * sideLength;
    }

    
    public int calculateVolume() {
        return sideLength * sideLength * sideLength;
    }
}
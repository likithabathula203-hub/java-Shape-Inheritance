class Sphere extends ThreeDimensionalShape {

    private double radius;

    public Sphere(double radius) {
        super("Sphere");
        this.radius = radius;
    }

    
    public int calculateSurfaceArea() {
        return (int)(4 * Math.PI * radius * radius);
    }

    
    public int calculateVolume() {
        return (int)((4.0/3.0) * Math.PI * radius * radius * radius);
    }
}
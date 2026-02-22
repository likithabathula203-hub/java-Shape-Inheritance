

public class Main {
    public static void main(String[] args) {

        Square sq = new Square(4);
		//sq.setSide(4);
        System.out.println("Square Area: " + sq.calculateArea());
        System.out.println("Square Perimeter: " + sq.calculatePerimeter());

        Rectangle rect = new Rectangle(6,4);
		//rect.setLength(6);
		//rect.setWidth(2);
		
        System.out.println("Rectangle Area: " + rect.calculateArea());
        System.out.println("Rectangle Perimeter: " + rect.calculatePerimeter());

        Cube cube = new Cube(4);
		//cube.setCube(4);
        System.out.println("Cube Surface Area: " + cube.calculateSurfaceArea());
        System.out.println("Cube Volume: " + cube.calculateVolume());

        Sphere sphere = new Sphere(3);
		//sphere.setSphere(3);
        System.out.println("Sphere Surface Area: " + sphere.calculateSurfaceArea());
        System.out.println("Sphere Volume: " + sphere.calculateVolume());
    }
}

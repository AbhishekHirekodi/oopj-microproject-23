
public class Main {

    public static void main(String[] args) {

        // Create original Point
        Point p1 = new Point(10, 20);

        System.out.print("Original Point: ");
        p1.display();

        // Translate original Point
        Point p2 = p1.translate(5, 3);

        System.out.print("Translated Point: ");
        p2.display();

        // Scale original Point
        Point p3 = p1.scale(2);

        System.out.print("Scaled Point: ");
        p3.display();

        // Check original Point remains unchanged
        System.out.print("Original Point After Operations: ");
        p1.display();
    }
}

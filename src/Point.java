
public class Point {

    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Returns a new translated Point
    public Point translate(double dx, double dy) {
        return new Point(x + dx, y + dy);
    }

    // Returns a new scaled Point
    public Point scale(double factor) {
        return new Point(x * factor, y * factor);
    }

    // Display coordinates
    public void display() {
        System.out.println("(" + x + ", " + y + ")");
    }
}

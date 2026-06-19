public class ShapeDemo {

    public static void printAreas(Shape[] shapes) {
        for (Shape s : shapes) {
            System.out.println(
                s.getClass().getSimpleName()
                + " Area = "
                + s.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape largest = shapes[0];

        for (Shape s : shapes) {
            if (s.getArea() > largest.getArea()) {
                largest = s;
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        try {

            Shape c = new Circle(5);
            Shape r = new Rectangle(4, 6);
            Shape t = new Triangle(5, 6, 7);

            Shape[] shapes = {c, r, t};

            System.out.println("Areas of Shapes");
            printAreas(shapes);

            Shape largestShape = largest(shapes);

            System.out.println("\nLargest Shape:");
            System.out.println(
                largestShape.getClass().getSimpleName()
                + " Area = "
                + largestShape.getArea());

        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class PrintAreas {

    public static void printAreas(Shape[] shapes) {
        for (Shape s : shapes) {
            System.out.println(
                    s.getClass().getSimpleName()
                            + " Area = "
                            + s.getArea());
        }
    }

    public static void main(String[] args) {
        // Add test code here if needed.
    }
}

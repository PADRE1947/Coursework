public class ExceptionHandling {
    public static void main(String[] args) {
        try {
            Triangle t = new Triangle(2, 3, 10);
            System.out.println(t);
        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
public class Main {
    public static void main(String[] args) {
        // Валидные примеры
        try {
            Rectangle rect = new Rectangle(5, 10);
            System.out.println("Rectangle area: " + rect.getArea());
            System.out.println("Rectangle perimeter: " + rect.getPerimeter());

            Circle circle = new Circle(7);
            System.out.println("Circle area: " + circle.getArea());
            System.out.println("Circle perimeter: " + circle.getPerimeter());

            Triangle triangle = new Triangle(3, 4, 5);
            System.out.println("Triangle area: " + triangle.getArea());
            System.out.println("Triangle perimeter: " + triangle.getPerimeter());
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Невалидные примеры (для проверки исключений)
        System.out.println("\n--- Невалидные случаи ---");
        try {
            new Rectangle(5, -3);
        } catch (RuntimeException e) {
            System.out.println("Rectangle error: " + e.getMessage());
        }

        try {
            new Circle(0);
        } catch (RuntimeException e) {
            System.out.println("Circle error: " + e.getMessage());
        }

        try {
            new Triangle(1, 1, 3); // 1+1 <= 3 → невозможно
        } catch (RuntimeException e) {
            System.out.println("Triangle error: " + e.getMessage());
        }
    }
}
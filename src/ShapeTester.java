public class ShapeTester {
    public static void main(String[] args) {
        // Демонстрация полиморфизма через родительскую ссылку
        Shape[] shapes = {
                new Circle(5.0),
                new Rectangle(4.0, 6.0),
                new Square(3.0)
        };

        System.out.println("=== Информация о фигурах ===");
        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.println("Тип: " + shape.getType());
            System.out.println("Площадь: " + String.format("%.2f", shape.getArea()));
            System.out.println("Периметр: " + String.format("%.2f", shape.getPerimeter()));
            System.out.println("---");
        }

        // Демонстрация вызовов методов через родительскую ссылку
        Shape shapeRef = new Circle(3.0);
        System.out.println("Через родительскую ссылку:");
        System.out.println("getType(): " + shapeRef.getType());
        System.out.println("getArea(): " + String.format("%.2f", shapeRef.getArea()));
        System.out.println("getPerimeter(): " + String.format("%.2f", shapeRef.getPerimeter()));
    }
}
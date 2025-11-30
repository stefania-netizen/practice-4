public class AbstractShapeDemo {
    public static void main(String[] args) {
        // Создаем массив фигур
        AbstractShape[] shapes = {
                new AbstractCircle(5.0, "red", true),
                new AbstractRectangle(4.0, 6.0, "blue", false),
                new Square(3.0, "green", true)
        };

        System.out.println("=== Абстрактные фигуры ===");
        for (AbstractShape shape : shapes) {
            System.out.println(shape);
            System.out.println("Площадь: " + String.format("%.2f", shape.getArea()));
            System.out.println("Периметр: " + String.format("%.2f", shape.getPerimeter()));
            System.out.println("Цвет: " + shape.getColor());
            System.out.println("Заполнен: " + shape.isFilled());
            System.out.println("---");
        }

        // Тестируем Square
        Square square = new Square(5.0);
        System.out.println("Квадрат:");
        System.out.println("Сторона: " + square.getSide());
        System.out.println("Площадь: " + square.getArea());
        System.out.println("Периметр: " + square.getPerimeter());

        square.setSide(10.0);
        System.out.println("После изменения стороны на 10:");
        System.out.println("Площадь: " + square.getArea());
        System.out.println("Периметр: " + square.getPerimeter());
    }
}
public class AbstractCircle extends AbstractShape {
    protected double radius;

    // Конструкторы
    public AbstractCircle() {
        super();
        this.radius = 1.0;
    }

    public AbstractCircle(double radius) {
        super();
        this.radius = radius;
    }

    public AbstractCircle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    // Геттеры и сеттеры
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Реализация абстрактных методов
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[" + super.toString() + ", radius=" + radius + "]";
    }
}
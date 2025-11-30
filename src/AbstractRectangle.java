public class AbstractRectangle extends AbstractShape {
    protected double width;
    protected double length;

    // Конструкторы
    public AbstractRectangle() {
        super();
        this.width = 1.0;
        this.length = 1.0;
    }

    public AbstractRectangle(double width, double length) {
        super();
        this.width = width;
        this.length = length;
    }

    public AbstractRectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    // Геттеры и сеттеры
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    // Реализация абстрактных методов
    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + length);
    }

    @Override
    public String toString() {
        return "Rectangle[" + super.toString() + ", width=" + width + ", length=" + length + "]";
    }
}
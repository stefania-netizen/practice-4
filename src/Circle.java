public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Круг");
        this.radius = radius;
    }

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
        return super.toString() + ", радиус: " + radius + ", площадь: " + String.format("%.2f", getArea()) + ", периметр: " + String.format("%.2f", getPerimeter());
    }
}
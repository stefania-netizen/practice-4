public class Square extends Shape {
    private double side;

    public Square(double side) {
        super("Квадрат");
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return super.toString() + ", сторона: " + side + ", площадь: " + getArea() + ", периметр: " + getPerimeter();
    }
}
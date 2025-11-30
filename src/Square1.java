public class Square extends AbstractRectangle {
    // Конструкторы
    public Square() {
        super();
    }

    public Square(double side) {
        super(side, side);
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Геттеры и сеттеры для стороны
    public double getSide() {
        return width; // или length, так как они равны
    }

    public void setSide(double side) {
        this.width = side;
        this.length = side;
    }

    // Переопределяем сеттеры ширины и длины
    @Override
    public void setWidth(double width) {
        setSide(width);
    }

    @Override
    public void setLength(double length) {
        setSide(length);
    }

    @Override
    public String toString() {
        return "Square[" + super.toString() + "]";
    }
}
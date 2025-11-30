public abstract class AbstractShape {
    protected String color;
    protected boolean filled;

    // Конструкторы
    public AbstractShape() {
        this.color = "red";
        this.filled = true;
    }

    public AbstractShape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    // Геттеры и сеттеры
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // Абстрактные методы
    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public String toString() {
        return "Shape[color=" + color + ", filled=" + filled + "]";
    }
}
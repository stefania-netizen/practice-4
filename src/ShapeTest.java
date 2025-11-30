public class ShapeTest {
    public static void main(String[] args) {
        // Создаем объекты согласно листингу 4.1.3 с исправлениями

        // Upcast Circle to Shape
        AbstractShape s1 = new AbstractCircle(5.5, "RED", false);
        System.out.println("s1: " + s1); // Вызовет Circle.toString()
        System.out.println("s1.getArea(): " + s1.getArea()); // Circle.getArea()
        System.out.println("s1.getPerimeter(): " + s1.getPerimeter()); // Circle.getPerimeter()
        System.out.println("s1.getColor(): " + s1.getColor());
        System.out.println("s1.isFilled(): " + s1.isFilled());

        // ОШИБКА: нельзя вызвать getRadius() через Shape ссылку
        // System.out.println(s1.getRadius()); // КОМПИЛЯЦИОННАЯ ОШИБКА!
        System.out.println("// Ошибка: s1.getRadius() - метод getRadius() не определен в классе Shape");

        // Downcast back to Circle
        AbstractCircle c1 = (AbstractCircle) s1;
        System.out.println("c1: " + c1);
        System.out.println("c1.getArea(): " + c1.getArea());
        System.out.println("c1.getPerimeter(): " + c1.getPerimeter());
        System.out.println("c1.getColor(): " + c1.getColor());
        System.out.println("c1.isFilled(): " + c1.isFilled());
        System.out.println("c1.getRadius(): " + c1.getRadius()); // Теперь можно

        // ОШИБКА: нельзя создать экземпляр абстрактного класса
        // AbstractShape s2 = new AbstractShape(); // КОМПИЛЯЦИОННАЯ ОШИБКА!
        System.out.println("// Ошибка: new AbstractShape() - нельзя создать экземпляр абстрактного класса");

        // Upcast Rectangle to Shape
        AbstractShape s3 = new AbstractRectangle(1.0, 2.0, "RED", false);
        System.out.println("s3: " + s3);
        System.out.println("s3.getArea(): " + s3.getArea());
        System.out.println("s3.getPerimeter(): " + s3.getPerimeter());
        System.out.println("s3.getColor(): " + s3.getColor());

        // ОШИБКА: нельзя вызвать getLength() через Shape ссылку
        // System.out.println(s3.getLength()); // КОМПИЛЯЦИОННАЯ ОШИБКА!
        System.out.println("// Ошибка: s3.getLength() - метод getLength() не определен в классе Shape");

        // Downcast to Rectangle
        AbstractRectangle r1 = (AbstractRectangle) s3;
        System.out.println("r1: " + r1);
        System.out.println("r1.getArea(): " + r1.getArea());
        System.out.println("r1.getColor(): " + r1.getColor());
        System.out.println("r1.getLength(): " + r1.getLength()); // Теперь можно

        // Upcast Square to Shape
        AbstractShape s4 = new Square(6.6);
        System.out.println("s4: " + s4);
        System.out.println("s4.getArea(): " + s4.getArea());
        System.out.println("s4.getColor(): " + s4.getColor());

        // ОШИБКА: нельзя вызвать getSide() через Shape ссылку
        // System.out.println(s4.getSide()); // КОМПИЛЯЦИОННАЯ ОШИБКА!
        System.out.println("// Ошибка: s4.getSide() - метод getSide() не определен в классе Shape");

        // Downcast Shape s4 to Rectangle (валидно, так как Square наследуется от Rectangle)
        AbstractRectangle r2 = (AbstractRectangle) s4;
        System.out.println("r2: " + r2);
        System.out.println("r2.getArea(): " + r2.getArea());
        System.out.println("r2.getColor(): " + r2.getColor());

        // ОШИБКА: нельзя вызвать getSide() через Rectangle ссылку
        // System.out.println(r2.getSide()); // КОМПИЛЯЦИОННАЯ ОШИБКА!
        System.out.println("// Ошибка: r2.getSide() - метод getSide() не определен в классе Rectangle");

        System.out.println("r2.getLength(): " + r2.getLength());

        // Downcast Rectangle r2 to Square
        Square sq1 = (Square) r2;
        System.out.println("sq1: " + sq1);
        System.out.println("sq1.getArea(): " + sq1.getArea());
        System.out.println("sq1.getColor(): " + sq1.getColor());
        System.out.println("sq1.getSide(): " + sq1.getSide());
        System.out.println("sq1.getLength(): " + sq1.getLength());
    }
}
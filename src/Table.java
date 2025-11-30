public class Table extends Furniture {
    private int numberOfLegs;
    private String shape;

    public Table(String name, String material, double price, int numberOfLegs, String shape) {
        super(name, material, price);
        this.numberOfLegs = numberOfLegs;
        this.shape = shape;
    }

    @Override
    public void assemble() {
        System.out.println("Собираем стол '" + name + "': устанавливаем " + numberOfLegs + " ножек и столешницу");
    }

    public void use() {
        System.out.println("Используем стол '" + name + "' для работы или еды");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: стол, форма: " + shape + ", ножек: " + numberOfLegs);
    }
}
public abstract class Furniture {
    protected String name;
    protected String material;
    protected double price;

    public Furniture(String name, String material, double price) {
        this.name = name;
        this.material = material;
        this.price = price;
    }

    public abstract void assemble(); // Абстрактный метод сборки

    public void displayInfo() {
        System.out.println("Мебель: " + name + ", материал: " + material + ", цена: " + price + " руб.");
    }

    // Геттеры
    public String getName() { return name; }
    public String getMaterial() { return material; }
    public double getPrice() { return price; }
}
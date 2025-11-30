public class Wardrobe extends Furniture {
    private int numberOfDoors;
    private boolean hasMirror;

    public Wardrobe(String name, String material, double price, int numberOfDoors, boolean hasMirror) {
        super(name, material, price);
        this.numberOfDoors = numberOfDoors;
        this.hasMirror = hasMirror;
    }

    @Override
    public void assemble() {
        System.out.println("Собираем шкаф '" + name + "': устанавливаем " + numberOfDoors + " дверей" +
                (hasMirror ? " с зеркалом" : ""));
    }

    public void storeClothes() {
        System.out.println("Храним одежду в шкафу '" + name + "'");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: шкаф, дверей: " + numberOfDoors +
                (hasMirror ? ", с зеркалом" : ", без зеркала"));
    }
}
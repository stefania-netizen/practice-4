public class Chair extends Furniture {
    private boolean hasBackrest;

    public Chair(String name, String material, double price, boolean hasBackrest) {
        super(name, material, price);
        this.hasBackrest = hasBackrest;
    }

    @Override
    public void assemble() {
        System.out.println("Собираем стул '" + name + "': прикручиваем ножки" +
                (hasBackrest ? " и спинку" : ""));
    }

    public void sit() {
        System.out.println("Сидим на стуле '" + name + "'");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: стул" + (hasBackrest ? " со спинкой" : " без спинки"));
    }
}
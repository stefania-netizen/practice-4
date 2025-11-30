import java.util.ArrayList;
import java.util.List;

public class FurnitureShop {
    private List<Furniture> furnitureList;

    public FurnitureShop() {
        furnitureList = new ArrayList<>();
    }

    public void addFurniture(Furniture furniture) {
        furnitureList.add(furniture);
        System.out.println("Добавлена мебель: " + furniture.getName());
    }

    public void displayAllFurniture() {
        System.out.println("=== ВСЯ МЕБЕЛЬ В МАГАЗИНЕ ===");
        if (furnitureList.isEmpty()) {
            System.out.println("Магазин пуст");
        } else {
            for (Furniture furniture : furnitureList) {
                furniture.displayInfo();
                System.out.println("---");
            }
        }
    }

    public void assembleAllFurniture() {
        System.out.println("=== СБОРКА ВСЕЙ МЕБЕЛИ ===");
        for (Furniture furniture : furnitureList) {
            furniture.assemble();
        }
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (Furniture furniture : furnitureList) {
            total += furniture.getPrice();
        }
        return total;
    }

    public List<Furniture> findFurnitureByMaterial(String material) {
        List<Furniture> result = new ArrayList<>();
        for (Furniture furniture : furnitureList) {
            if (furniture.getMaterial().equalsIgnoreCase(material)) {
                result.add(furniture);
            }
        }
        return result;
    }
}
public class FurnitureDemo {
    public static void main(String[] args) {
        // Создаем магазин мебели
        FurnitureShop shop = new FurnitureShop();

        // Добавляем мебель в магазин
        shop.addFurniture(new Chair("Офисный стул", "металл/ткань", 3500, true));
        shop.addFurniture(new Chair("Табурет", "дерево", 1200, false));
        shop.addFurniture(new Table("Обеденный стол", "дерево", 8500, 4, "прямоугольный"));
        shop.addFurniture(new Table("Компьютерный стол", "ДСП", 5200, 4, "угловой"));
        shop.addFurniture(new Wardrobe("Гардеробный шкаф", "дерево", 15000, 2, true));
        shop.addFurniture(new Wardrobe("Кухонный шкаф", "ДСП", 7200, 1, false));

        System.out.println();

        // Демонстрируем всю мебель
        shop.displayAllFurniture();

        System.out.println();

        // Собираем всю мебель
        shop.assembleAllFurniture();

        System.out.println();

        // Рассчитываем общую стоимость
        System.out.println("Общая стоимость всей мебели: " + shop.calculateTotalPrice() + " руб.");

        System.out.println();

        // Поиск мебели по материалу
        System.out.println("=== МЕБЕЛЬ ИЗ ДЕРЕВА ===");
        List<Furniture> woodenFurniture = shop.findFurnitureByMaterial("дерево");
        for (Furniture furniture : woodenFurniture) {
            furniture.displayInfo();
        }

        // Демонстрация специфических методов
        System.out.println("\n=== СПЕЦИФИЧЕСКИЕ МЕТОДЫ ===");
        Chair chair = new Chair("Эргономичный стул", "пластик", 4200, true);
        chair.assemble();
        chair.sit();

        Table table = new Table("Журнальный столик", "стекло", 6300, 1, "круглый");
        table.assemble();
        table.use();
    }
}
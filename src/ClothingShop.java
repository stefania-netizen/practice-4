public class ClothingShop {
    public static void main(String[] args) {
        // Создаем массив одежды
        Clothes[] clothes = {
                new TShirt(Size.M, 25.0, "Красный"),
                new Pants(Size.L, 45.0, "Синий"),
                new Skirt(Size.S, 35.0, "Черный"),
                new Tie(Size.M, 15.0, "Зеленый"),
                new TShirt(Size.XS, 20.0, "Белый")
        };

        // Создаем ателье и тестируем методы
        Atelier atelier = new Atelier();
        atelier.dressWomen(clothes);
        System.out.println();
        atelier.dressMan(clothes);
    }
}
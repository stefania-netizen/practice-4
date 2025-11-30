public class Atelier {
    public void dressWomen(Clothes[] clothes) {
        System.out.println("=== Женская одежда ===");
        for (Clothes cloth : clothes) {
            if (cloth instanceof WomenClothing) {
                ((WomenClothing) cloth).dressWomen();
            }
        }
    }

    public void dressMan(Clothes[] clothes) {
        System.out.println("=== Мужская одежда ===");
        for (Clothes cloth : clothes) {
            if (cloth instanceof MenClothing) {
                ((MenClothing) cloth).dressMan();
            }
        }
    }
}

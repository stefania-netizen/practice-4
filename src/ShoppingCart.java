import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Товар '" + product.getName() + "' добавлен в корзину");
    }

    public void showCart() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println("=== Корзина ===");
            double total = 0;
            for (Product product : products) {
                System.out.println(product);
                total += product.getPrice();
            }
            System.out.println("Итого: " + total + " руб.");
        }
    }

    public void purchase() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста, нечего покупать");
        } else {
            System.out.println("Покупка завершена! Спасибо за заказ!");
            products.clear();
        }
    }
}
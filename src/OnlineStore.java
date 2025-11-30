import java.util.*;

public class OnlineStore {
    private Map<Category, List<Product>> catalog = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public OnlineStore() {
        initializeCatalog();
    }

    private void initializeCatalog() {
        // Инициализация каталога товаров
        catalog.put(Category.ELECTRONICS, Arrays.asList(
                new Product("Смартфон", 30000, Category.ELECTRONICS),
                new Product("Ноутбук", 50000, Category.ELECTRONICS)
        ));
        catalog.put(Category.BOOKS, Arrays.asList(
                new Product("Java для начинающих", 1500, Category.BOOKS),
                new Product("Алгоритмы", 2000, Category.BOOKS)
        ));
        catalog.put(Category.CLOTHING, Arrays.asList(
                new Product("Футболка", 1000, Category.CLOTHING),
                new Product("Джинсы", 2500, Category.CLOTHING)
        ));
    }

    public void start() {
        System.out.println("=== Интернет-магазин ===");

        // Аутентификация
        User user = new User("user", "password");
        System.out.print("Введите логин: ");
        String login = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();

        if (!user.authenticate(login, password)) {
            System.out.println("Ошибка аутентификации!");
            return;
        }

        System.out.println("Добро пожаловать, " + login + "!");

        ShoppingCart cart = new ShoppingCart();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Меню ===");
            System.out.println("1. Просмотр каталогов");
            System.out.println("2. Просмотр товаров каталога");
            System.out.println("3. Добавить товар в корзину");
            System.out.println("4. Просмотр корзины");
            System.out.println("5. Покупка");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    showCategories();
                    break;
                case 2:
                    showProductsByCategory();
                    break;
                case 3:
                    addToCart(cart);
                    break;
                case 4:
                    cart.showCart();
                    break;
                case 5:
                    cart.purchase();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private void showCategories() {
        System.out.println("\n=== Каталоги товаров ===");
        for (Category category : Category.values()) {
            System.out.println(category.ordinal() + 1 + ". " + category.getName());
        }
    }

    private void showProductsByCategory() {
        showCategories();
        System.out.print("Выберите каталог: ");
        int categoryIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (categoryIndex >= 0 && categoryIndex < Category.values().length) {
            Category selectedCategory = Category.values()[categoryIndex];
            List<Product> products = catalog.get(selectedCategory);

            System.out.println("\n=== " + selectedCategory.getName() + " ===");
            for (int i = 0; i < products.size(); i++) {
                System.out.println((i + 1) + ". " + products.get(i));
            }
        } else {
            System.out.println("Неверный выбор каталога");
        }
    }

    private void addToCart(ShoppingCart cart) {
        showCategories();
        System.out.print("Выберите каталог: ");
        int categoryIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (categoryIndex >= 0 && categoryIndex < Category.values().length) {
            Category selectedCategory = Category.values()[categoryIndex];
            List<Product> products = catalog.get(selectedCategory);

            System.out.println("\n=== " + selectedCategory.getName() + " ===");
            for (int i = 0; i < products.size(); i++) {
                System.out.println((i + 1) + ". " + products.get(i));
            }

            System.out.print("Выберите товар: ");
            int productIndex = scanner.nextInt() - 1;
            scanner.nextLine();

            if (productIndex >= 0 && productIndex < products.size()) {
                cart.addProduct(products.get(productIndex));
            } else {
                System.out.println("Неверный выбор товара");
            }
        } else {
            System.out.println("Неверный выбор каталога");
        }
    }

    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();
        store.start();
    }
}
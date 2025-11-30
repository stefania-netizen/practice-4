public enum Category {
    ELECTRONICS("Электроника"),
    BOOKS("Книги"),
    CLOTHING("Одежда"),
    SPORTS("Спорт");

    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
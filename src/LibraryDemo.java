public class LibraryDemo {
    public static void main(String[] args) {
        // Создаем массив читателей
        Reader[] readers = {
                new Reader("Петров В. В.", "12345", "Информатика", "15.05.1995", "+7-123-456-7890"),
                new Reader("Иванова А. С.", "12346", "Математика", "20.08.1998", "+7-987-654-3210"),
                new Reader("Сидоров П. И.", "12347", "Физика", "10.12.1996", "+7-555-123-4567")
        };

        // Создаем книги
        Book book1 = new Book("Приключения", "Джек Лондон");
        Book book2 = new Book("Словарь", "Иванов И.И.");
        Book book3 = new Book("Энциклопедия", "Петров П.П.");

        System.out.println("=== Действия читателей ===");

        // Тестируем перегруженные методы takeBook
        readers[0].takeBook(3);
        readers[1].takeBook("Приключения", "Словарь", "Энциклопедия");
        readers[2].takeBook(book1, book2, book3);

        System.out.println("\n--- Возврат книг ---");

        // Тестируем перегруженные методы returnBook
        readers[0].returnBook(3);
        readers[1].returnBook("Приключения", "Словарь", "Энциклопедия");
        readers[2].returnBook(book1, book2, book3);
    }
}

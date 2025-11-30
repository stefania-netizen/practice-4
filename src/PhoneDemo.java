public class PhoneDemo {
    public static void main(String[] args) {
        // 1) Создаем три экземпляра телефона
        Phone phone1 = new Phone("+7-123-456-7890", "iPhone 15", 171.0);
        Phone phone2 = new Phone("+7-987-654-3210", "Samsung Galaxy S24", 167.0);
        Phone phone3 = new Phone("+7-555-123-4567", "Google Pixel 8", 187.0);

        // 2) Выводим значения переменных
        System.out.println("=== Информация о телефонах ===");
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);

        System.out.println("\n=== Тестирование методов ===");

        // 6) Вызываем методы для каждого объекта
        phone1.receiveCall("Анна");
        System.out.println("Номер: " + phone1.getNumber());

        phone2.receiveCall("Петр");
        System.out.println("Номер: " + phone2.getNumber());

        phone3.receiveCall("Мария");
        System.out.println("Номер: " + phone3.getNumber());

        // 12) Вызываем перегруженный метод
        System.out.println("\n=== Перегруженный метод ===");
        phone1.receiveCall("Анна", "+7-999-888-7766");

        // 13-14) Метод sendMessage
        System.out.println("\n=== Отправка сообщений ===");
        phone1.sendMessage("+7-111-222-3333", "+7-444-555-6666", "+7-777-888-9999");
    }
}
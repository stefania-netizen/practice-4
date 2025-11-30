public class PersonDemo {
    public static void main(String[] args) {
        // Создаем два объекта разными конструкторами
        Person person1 = new Person(); // Конструктор без параметров
        Person person2 = new Person("Иван Петров", 25); // Конструктор с параметрами

        System.out.println("=== Информация о людях ===");
        System.out.println(person1);
        System.out.println(person2);

        System.out.println("\n=== Действия ===");
        person1.move();
        person1.talk();

        person2.move();
        person2.talk();
    }
}
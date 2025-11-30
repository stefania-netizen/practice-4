public class StudentDemo {
    public static void main(String[] args) {
        // Создаем массив объектов суперкласса
        Student[] students = {
                new SchoolStudent("Петя Иванов", 12, "Школа №15", 6),
                new UniversityStudent("Мария Сидорова", 20, "МГУ", "Информатика", 3),
                new SchoolStudent("Анна Петрова", 15, "Лицей №3", 9),
                new UniversityStudent("Алексей Козлов", 22, "МФТИ", "Физика", 4),
                new SchoolStudent("Дмитрий Смирнов", 10, "Гимназия №1", 4)
        };

        // Заполняем массив объектами
        System.out.println("=== Все учащиеся ===");
        for (Student student : students) {
            System.out.println(student);
            student.study();
            System.out.println("---");
        }

        // Показываем отдельно студентов и школьников
        System.out.println("\n=== Только школьники ===");
        for (Student student : students) {
            if (student instanceof SchoolStudent) {
                System.out.println(student);
            }
        }

        System.out.println("\n=== Только студенты ВУЗов ===");
        for (Student student : students) {
            if (student instanceof UniversityStudent) {
                System.out.println(student);
            }
        }
    }
}
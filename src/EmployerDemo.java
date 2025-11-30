public class EmployerDemo {
    public static void main(String[] args) {
        // б) Создаем переменную типа Employer, которая ссылается на объект типа Manager
        Employer employer1 = new Manager("Иван", "Петров", 50000, 150000);
        Employer employer2 = new Employer("Мария", "Сидорова", 40000);
        Employer employer3 = new Manager("Алексей", "Иванов", 60000, 200000);

        // г) Создаем массив типа Employer
        Employer[] employers = {employer1, employer2, employer3};

        System.out.println("=== Доходы сотрудников ===");
        for (Employer employer : employers) {
            System.out.println(employer.getFullName() + ": " + employer.getIncome() + " руб./год");

            // Демонстрация полиморфизма
            if (employer instanceof Manager) {
                Manager manager = (Manager) employer;
                System.out.println("  (включая доп. выплаты: " + manager.getAverageSum() + " руб.)");
            }
        }

        // Демонстрация работы через родительскую ссылку
        System.out.println("\n=== Работа через родительскую ссылку ===");
        Employer empRef = new Manager("Ольга", "Смирнова", 45000, 120000);
        System.out.println("getIncome() через Employer ссылку: " + empRef.getIncome());
    }
}
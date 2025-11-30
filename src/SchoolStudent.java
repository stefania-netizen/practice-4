public class SchoolStudent extends Student {
    private int grade; // Класс

    public SchoolStudent(String name, int age, String school, int grade) {
        super(name, age, school);
        this.grade = grade;
    }

    @Override
    public void study() {
        System.out.println(name + " учится в " + grade + " классе школы " + educationalInstitution);
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Школьник: " + name + ", возраст: " + age + ", школа: " + educationalInstitution + ", класс: " + grade;
    }
}
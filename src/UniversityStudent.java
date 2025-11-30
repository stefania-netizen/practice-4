public class UniversityStudent extends Student {
    private String major; // Специальность
    private int year; // Курс

    public UniversityStudent(String name, int age, String university, String major, int year) {
        super(name, age, university);
        this.major = major;
        this.year = year;
    }

    @Override
    public void study() {
        System.out.println(name + " учится на " + year + " курсе по специальности " + major + " в " + educationalInstitution);
    }

    public String getMajor() {
        return major;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", возраст: " + age + ", ВУЗ: " + educationalInstitution +
                ", специальность: " + major + ", курс: " + year;
    }
}
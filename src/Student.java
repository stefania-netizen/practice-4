public class Student {
    protected String name;
    protected int age;
    protected String educationalInstitution;

    public Student(String name, int age, String educationalInstitution) {
        this.name = name;
        this.age = age;
        this.educationalInstitution = educationalInstitution;
    }

    public void study() {
        System.out.println(name + " учится");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEducationalInstitution() {
        return educationalInstitution;
    }

    @Override
    public String toString() {
        return "Учащийся: " + name + ", возраст: " + age + ", учреждение: " + educationalInstitution;
    }
}
public class Manager extends Employer {
    private double averageSum; // Средняя сумма дополнительных выплат

    public Manager(String firstName, String lastName, double income, double averageSum) {
        super(firstName, lastName, income);
        this.averageSum = averageSum;
    }

    @Override
    public double getIncome() {
        return super.getIncome() + averageSum;
    }

    public double getAverageSum() {
        return averageSum;
    }

    @Override
    public String toString() {
        return "Manager: " + getFullName() + ", основной доход: " + (income * 12) +
                ", доп. выплаты: " + averageSum + ", общий доход: " + getIncome();
    }
}
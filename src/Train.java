public class Train extends Transport {
    private int numberOfCars;

    public Train(String name, double speed, double costPerKm, int capacity, int numberOfCars) {
        super(name, speed, costPerKm, capacity);
        this.numberOfCars = numberOfCars;
    }

    @Override
    public double calculateTime(double distance) {
        // Поезда могут иметь дополнительные остановки
        return (distance / speed) * 1.1;
    }

    @Override
    public double calculatePassengerCost(double distance, int passengers) {
        if (passengers > capacity) {
            System.out.println("Внимание! Превышена вместимость поезда");
            return -1;
        }
        double baseCost = distance * costPerKm;
        // Скидка для групп
        if (passengers > 10) {
            baseCost *= 0.85;
        }
        return baseCost * passengers;
    }

    @Override
    public double calculateCargoCost(double distance, double weight) {
        double baseCost = distance * costPerKm;
        // Железнодорожные перевозки дешевле за кг
        return baseCost + (weight * 5);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: поезд, количество вагонов: " + numberOfCars);
    }
}
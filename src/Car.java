public class Car extends Transport {
    private String fuelType;

    public Car(String name, double speed, double costPerKm, int capacity, String fuelType) {
        super(name, speed, costPerKm, capacity);
        this.fuelType = fuelType;
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed; // время в часах
    }

    @Override
    public double calculatePassengerCost(double distance, int passengers) {
        if (passengers > capacity) {
            System.out.println("Внимание! Превышена вместимость автомобиля");
            return -1;
        }
        return distance * costPerKm;
    }

    @Override
    public double calculateCargoCost(double distance, double weight) {
        double baseCost = distance * costPerKm;
        // Дополнительная плата за вес (предположим 10 руб/кг свыше 100 кг)
        if (weight > 100) {
            baseCost += (weight - 100) * 10;
        }
        return baseCost;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: автомобиль, топливо: " + fuelType);
    }
}
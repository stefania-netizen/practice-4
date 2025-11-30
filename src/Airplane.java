public class Airplane extends Transport {
    private double flightAltitude;

    public Airplane(String name, double speed, double costPerKm, int capacity, double flightAltitude) {
        super(name, speed, costPerKm, capacity);
        this.flightAltitude = flightAltitude;
    }

    @Override
    public double calculateTime(double distance) {
        // Учитываем время взлета и посадки (1 час)
        return (distance / speed) + 1;
    }

    @Override
    public double calculatePassengerCost(double distance, int passengers) {
        if (passengers > capacity) {
            System.out.println("Внимание! Превышена вместимость самолета");
            return -1;
        }
        // Для самолета стоимость зависит от класса обслуживания
        double baseCost = distance * costPerKm;
        if (distance > 1000) {
            baseCost *= 0.9; // скидка на длинные перелеты
        }
        return baseCost * passengers;
    }

    @Override
    public double calculateCargoCost(double distance, double weight) {
        double baseCost = distance * costPerKm;
        // Авиаперевозки дороже за кг
        return baseCost + (weight * 50);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: самолет, высота полета: " + flightAltitude + " м");
    }
}
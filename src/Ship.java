public class Ship extends Transport {
    private double displacement; // водоизмещение

    public Ship(String name, double speed, double costPerKm, int capacity, double displacement) {
        super(name, speed, costPerKm, capacity);
        this.displacement = displacement;
    }

    @Override
    public double calculateTime(double distance) {
        // Корабли медленнее на коротких расстояниях из-за маневров
        return (distance / speed) * 1.2;
    }

    @Override
    public double calculatePassengerCost(double distance, int passengers) {
        if (passengers > capacity) {
            System.out.println("Внимание! Превышена вместимость корабля");
            return -1;
        }
        double baseCost = distance * costPerKm;
        // Морские перевозки могут иметь сезонные цены
        if (distance > 500) {
            baseCost *= 0.8; // скидка на длинные морские путешествия
        }
        return baseCost * passengers;
    }

    @Override
    public double calculateCargoCost(double distance, double weight) {
        double baseCost = distance * costPerKm;
        // Морские перевозки самые дешевые за кг
        return baseCost + (weight * 2);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Тип: корабль, водоизмещение: " + displacement + " т");
    }
}
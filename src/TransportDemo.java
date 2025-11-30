public class TransportDemo {
    public static void main(String[] args) {
        // Создаем различные транспортные средства
        Transport[] transports = {
                new Car("Toyota Camry", 90, 5, 4, "бензин"),
                new Airplane("Boeing 737", 800, 15, 180, 10000),
                new Train("Сапсан", 160, 3, 500, 10),
                new Ship("Круизный лайнер", 40, 8, 2000, 50000)
        };

        double distance = 500; // км
        int passengers = 150;
        double cargoWeight = 1000; // кг

        System.out.println("=== ИНФОРМАЦИЯ О ТРАНСПОРТЕ ===");
        for (Transport transport : transports) {
            transport.displayInfo();
            System.out.println();
        }

        System.out.println("=== РАСЧЕТ ПЕРЕВОЗКИ ПАССАЖИРОВ (" + passengers + " чел. на " + distance + " км) ===");
        for (Transport transport : transports) {
            double time = transport.calculateTime(distance);
            double cost = transport.calculatePassengerCost(distance, passengers);

            if (cost != -1) {
                System.out.println(transport.getName() + ":");
                System.out.println("  Время: " + String.format("%.2f", time) + " часов");
                System.out.println("  Стоимость: " + String.format("%.2f", cost) + " руб.");
            } else {
                System.out.println(transport.getName() + ": невозможно перевезти " + passengers + " пассажиров");
            }
            System.out.println();
        }

        System.out.println("=== РАСЧЕТ ПЕРЕВОЗКИ ГРУЗА (" + cargoWeight + " кг на " + distance + " км) ===");
        for (Transport transport : transports) {
            double time = transport.calculateTime(distance);
            double cost = transport.calculateCargoCost(distance, cargoWeight);

            System.out.println(transport.getName() + ":");
            System.out.println("  Время: " + String.format("%.2f", time) + " часов");
            System.out.println("  Стоимость: " + String.format("%.2f", cost) + " руб.");
            System.out.println();
        }

        // Сравнительный анализ
        System.out.println("=== СРАВНИТЕЛЬНЫЙ АНАЛИЗ ===");
        System.out.println("Самый быстрый для " + distance + " км:");
        Transport fastest = findFastestTransport(transports, distance);
        System.out.println("  " + fastest.getName() + " (" + String.format("%.2f", fastest.calculateTime(distance)) + " часов)");

        System.out.println("\nСамый дешевый для " + passengers + " пассажиров:");
        Transport cheapestPassenger = findCheapestPassengerTransport(transports, distance, passengers);
        if (cheapestPassenger != null) {
            System.out.println("  " + cheapestPassenger.getName() + " (" +
                    String.format("%.2f", cheapestPassenger.calculatePassengerCost(distance, passengers)) + " руб.)");
        }

        System.out.println("\nСамый дешевый для груза " + cargoWeight + " кг:");
        Transport cheapestCargo = findCheapestCargoTransport(transports, distance, cargoWeight);
        System.out.println("  " + cheapestCargo.getName() + " (" +
                String.format("%.2f", cheapestCargo.calculateCargoCost(distance, cargoWeight)) + " руб.)");
    }

    // Вспомогательные методы для сравнения
    private static Transport findFastestTransport(Transport[] transports, double distance) {
        Transport fastest = transports[0];
        for (Transport transport : transports) {
            if (transport.calculateTime(distance) < fastest.calculateTime(distance)) {
                fastest = transport;
            }
        }
        return fastest;
    }

    private static Transport findCheapestPassengerTransport(Transport[] transports, double distance, int passengers) {
        Transport cheapest = null;
        for (Transport transport : transports) {
            double cost = transport.calculatePassengerCost(distance, passengers);
            if (cost != -1 && (cheapest == null || cost < cheapest.calculatePassengerCost(distance, passengers))) {
                cheapest = transport;
            }
        }
        return cheapest;
    }

    private static Transport findCheapestCargoTransport(Transport[] transports, double distance, double weight) {
        Transport cheapest = transports[0];
        for (Transport transport : transports) {
            if (transport.calculateCargoCost(distance, weight) < cheapest.calculateCargoCost(distance, weight)) {
                cheapest = transport;
            }
        }
        return cheapest;
    }
}
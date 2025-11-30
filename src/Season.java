public enum Season {
    WINTER("Зима", -5.0) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    },
    SPRING("Весна", 10.0) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    },
    SUMMER("Лето", 25.0) {
        @Override
        public String getDescription() {
            return "Теплое время года";
        }
    },
    AUTUMN("Осень", 8.0) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    };

    private final String name;
    private final double averageTemperature;

    Season(String name, double averageTemperature) {
        this.name = name;
        this.averageTemperature = averageTemperature;
    }

    public String getName() {
        return name;
    }

    public double getAverageTemperature() {
        return averageTemperature;
    }

    public abstract String getDescription();

    public static void printSeasonInfo(Season season) {
        switch (season) {
            case SUMMER:
                System.out.println("Я люблю лето");
                break;
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }

    public static void main(String[] args) {
        // 1) Создать переменную с любимым временем года
        Season favoriteSeason = Season.SUMMER;
        System.out.println("Мое любимое время года: " + favoriteSeason.getName());
        System.out.println("Средняя температура: " + favoriteSeason.getAverageTemperature());
        System.out.println("Описание: " + favoriteSeason.getDescription());

        System.out.println("\n---");

        // 2) Использование метода с switch
        printSeasonInfo(favoriteSeason);

        System.out.println("\n---");

        // 6) Цикл с информацией о всех временах года
        System.out.println("Все времена года:");
        for (Season season : Season.values()) {
            System.out.println(season.getName() +
                    " | Средняя температура: " + season.getAverageTemperature() +
                    "°C | " + season.getDescription());
        }
    }
}
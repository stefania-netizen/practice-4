public class ComputerDemo {
    public static void main(String[] args) {
        // Создаем компоненты компьютера
        Processor processor = new Processor(ProcessorBrand.INTEL, "Core i7-12700K", 3.6, 12);
        Memory memory = new Memory(MemoryBrand.CORSAIR, "Vengeance", 32, "DDR4");
        Monitor monitor = new Monitor(MonitorBrand.DELL, "UltraSharp", 27.0, "2560x1440");

        // Создаем компьютер
        Computer computer = new Computer("Gaming PC Pro", processor, memory, monitor);

        // Тестируем методы
        computer.displaySpecifications();
        System.out.println();
        computer.start();
        computer.shutdown();
    }
}

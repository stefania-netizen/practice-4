public class Computer {
    private Processor processor;
    private Memory memory;
    private Monitor monitor;
    private String computerModel;

    public Computer(String computerModel, Processor processor, Memory memory, Monitor monitor) {
        this.computerModel = computerModel;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
    }

    public void displaySpecifications() {
        System.out.println("=== Характеристики компьютера ===");
        System.out.println("Модель: " + computerModel);
        System.out.println("Процессор: " + processor.getInfo());
        System.out.println("Память: " + memory.getInfo());
        System.out.println("Монитор: " + monitor.getInfo());
    }

    public void start() {
        System.out.println("Компьютер " + computerModel + " запускается...");
    }

    public void shutdown() {
        System.out.println("Компьютер " + computerModel + " выключается...");
    }

    // Геттеры
    public Processor getProcessor() { return processor; }
    public Memory getMemory() { return memory; }
    public Monitor getMonitor() { return monitor; }
    public String getComputerModel() { return computerModel; }
}
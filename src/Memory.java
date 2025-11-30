public class Memory {
    private MemoryBrand brand;
    private String model;
    private int size; // в GB
    private String type; // DDR3, DDR4, DDR5

    public Memory(MemoryBrand brand, String model, int size, String type) {
        this.brand = brand;
        this.model = model;
        this.size = size;
        this.type = type;
    }

    public String getInfo() {
        return brand + " " + model + " " + size + "GB " + type;
    }

    // Геттеры
    public MemoryBrand getBrand() { return brand; }
    public String getModel() { return model; }
    public int getSize() { return size; }
    public String getType() { return type; }
}
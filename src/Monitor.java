public class Monitor {
    private MonitorBrand brand;
    private String model;
    private double size; // в дюймах
    private String resolution;

    public Monitor(MonitorBrand brand, String model, double size, String resolution) {
        this.brand = brand;
        this.model = model;
        this.size = size;
        this.resolution = resolution;
    }

    public String getInfo() {
        return brand + " " + model + " " + size + "\" " + resolution;
    }

    // Геттеры
    public MonitorBrand getBrand() { return brand; }
    public String getModel() { return model; }
    public double getSize() { return size; }
    public String getResolution() { return resolution; }
}
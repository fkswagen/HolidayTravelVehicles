public class Vehicle {
    private String serialNumber;
    private String name;
    private String model;
    private int Year;
    private String manufacturer;
    private double cost;

    public Vehicle(String serialNumber, String name, String model, int year, String manufacturer, double cost) {
        this.serialNumber = serialNumber;
        this.name = name;
        this.model = model;
        this.Year = year;
        this.manufacturer = manufacturer;
        this.cost = cost;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return Year;
    }

    public void setYear(int year) {
        this.Year = year;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManafacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

}

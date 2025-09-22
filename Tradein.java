class TradeIn {
    private String serialNumber;
    private String make;
    private String model;
    private int year;
    private double TradeInAllowance;

    public TradeIn(String serialNumber, String make, String model, int year, double TradeInAllowance) {
        this.serialNumber = serialNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.TradeInAllowance = TradeInAllowance;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getTradeInAllowance() {
        return TradeInAllowance;
    }

    public void setTradeInAllowance(double TradeInAllowance) {
        this.TradeInAllowance = TradeInAllowance;
    }
}
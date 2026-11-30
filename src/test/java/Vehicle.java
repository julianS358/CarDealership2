public class Vehicle implements VehicleInterface, Comparable<Vehicle> {
    protected String brand;
    protected String model;
    protected double basePrice;
    protected int age;
    protected double km;
    protected FuelType fuelType;

    public Vehicle(String brand, String model, double basePrice, int age, double km, FuelType fuelType) {
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.age = age;
        this.km = km;
        this.fuelType = fuelType;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getKm() { return km; }
    public void setKm(double km) { this.km = km; }
    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }

    @Override
    public void applyDiscount(int percentage) {
        this.basePrice -= this.basePrice * (percentage / 100.0);
    }

    @Override
    public int getFinalPrice() {
        double price = basePrice - (age * 150000.0);
        if (price < 200000.0) {
            price = 200000.0;
        }
        if (fuelType == FuelType.HYBRID) {
            price *= 1.15;
        } else if (fuelType == FuelType.DIESEL) {
            price *= 1.05;
        }
        return (int) Math.round(price);
    }

    @Override
    public double averageKmPerYear() {
        return age == 0 ? km : km / age;
    }

    @Override
    public int compareTo(Vehicle other) {
        int priceCmp = Integer.compare(this.getFinalPrice(), other.getFinalPrice());
        if (priceCmp != 0) return priceCmp;
        int brandCmp = this.brand.compareTo(other.brand);
        if (brandCmp != 0) return brandCmp;
        return this.model.compareTo(other.model);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s) | Age: %d yrs | Km: %.0f | Avg Km/Yr: %.1f | Final Price: %d",
                brand, model, fuelType, age, km, averageKmPerYear(), getFinalPrice());
    }
}
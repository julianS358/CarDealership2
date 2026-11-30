import java.util.logging.Logger;

/**
 * Represents a standard vehicle in the dealership inventory.
 * Implements {@link VehicleInterface} and {@link Comparable} for sorting by final price, brand, and model.
 */
public class Vehicle implements VehicleInterface, Comparable<Vehicle> {
    private static final Logger LOGGER = AppLogger.getLogger();

    /** Manufacturer brand name. */
    protected String brand;
    /** Vehicle model name. */
    protected String model;
    /** Base price before depreciation or fuel surcharges. */
    protected double basePrice;
    /** Age of the vehicle in years. */
    protected int age;
    /** Total odometer reading in kilometers. */
    protected double km;
    /** Fuel type of the vehicle. */
    protected FuelType fuelType;

    /**
     * Constructs a new {@code Vehicle} with the specified details.
     *
     * @param brand     the manufacturer brand name
     * @param model     the model name
     * @param basePrice the initial base price
     * @param age       the age in years
     * @param km        the total distance driven in kilometers
     * @param fuelType  the {@link FuelType} of the vehicle
     */
    public Vehicle(String brand, String model, double basePrice, int age, double km, FuelType fuelType) {
        LOGGER.info("Creating Vehicle: " + brand + " " + model);
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.age = age;
        this.km = km;
        this.fuelType = fuelType;
    }

    /**
     * Returns the manufacturer brand name.
     *
     * @return the brand name
     */
    public String getBrand() {
        LOGGER.info("Called getBrand() for " + brand + " " + model);
        return brand;
    }

    /**
     * Updates the manufacturer brand name.
     *
     * @param brand the new brand name
     */
    public void setBrand(String brand) {
        LOGGER.info("Called setBrand(" + brand + ")");
        this.brand = brand;
    }

    /**
     * Returns the vehicle model name.
     *
     * @return the model name
     */
    public String getModel() {
        LOGGER.info("Called getModel() for " + brand + " " + model);
        return model;
    }

    /**
     * Updates the vehicle model name.
     *
     * @param model the new model name
     */
    public void setModel(String model) {
        LOGGER.info("Called setModel(" + model + ")");
        this.model = model;
    }

    /**
     * Returns the base price of the vehicle.
     *
     * @return the base price
     */
    public double getBasePrice() {
        LOGGER.info("Called getBasePrice() for " + brand + " " + model);
        return basePrice;
    }

    /**
     * Updates the base price of the vehicle.
     *
     * @param basePrice the new base price
     */
    public void setBasePrice(double basePrice) {
        LOGGER.info("Called setBasePrice(" + basePrice + ") for " + brand + " " + model);
        this.basePrice = basePrice;
    }

    /**
     * Returns the age of the vehicle in years.
     *
     * @return the vehicle age
     */
    public int getAge() {
        LOGGER.info("Called getAge() for " + brand + " " + model);
        return age;
    }

    /**
     * Updates the age of the vehicle in years.
     *
     * @param age the new age in years
     */
    public void setAge(int age) {
        LOGGER.info("Called setAge(" + age + ") for " + brand + " " + model);
        this.age = age;
    }

    /**
     * Returns the odometer mileage in kilometers.
     *
     * @return total kilometers driven
     */
    public double getKm() {
        LOGGER.info("Called getKm() for " + brand + " " + model);
        return km;
    }

    /**
     * Updates the odometer mileage in kilometers.
     *
     * @param km the new mileage in kilometers
     */
    public void setKm(double km) {
        LOGGER.info("Called setKm(" + km + ") for " + brand + " " + model);
        this.km = km;
    }

    /**
     * Returns the fuel type of the vehicle.
     *
     * @return the {@link FuelType}
     */
    public FuelType getFuelType() {
        LOGGER.info("Called getFuelType() for " + brand + " " + model);
        return fuelType;
    }

    /**
     * Updates the fuel type of the vehicle.
     *
     * @param fuelType the new {@link FuelType}
     */
    public void setFuelType(FuelType fuelType) {
        LOGGER.info("Called setFuelType(" + fuelType + ") for " + brand + " " + model);
        this.fuelType = fuelType;
    }

    /**
     * Reduces {@code basePrice} by the given percentage.
     *
     * @param percentage discount percentage to apply
     */
    @Override
    public void applyDiscount(int percentage) {
        LOGGER.info("Applying " + percentage + "% discount to " + brand + " " + model);
        this.basePrice -= this.basePrice * (percentage / 100.0);
    }

    /**
     * Calculates the final price accounting for age depreciation (150,000 per year,
     * minimum 200,000) and fuel type multipliers (+15% for HYBRID, +5% for DIESEL).
     *
     * @return the rounded final price
     */
    @Override
    public int getFinalPrice() {
        LOGGER.info("Calculating final price for " + brand + " " + model);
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

    /**
     * Computes average annual distance driven.
     *
     * @return {@code km / age} if {@code age > 0}, otherwise {@code km}
     */
    @Override
    public double averageKmPerYear() {
        LOGGER.info("Calculating average km per year for " + brand + " " + model);
        return age == 0 ? km : km / age;
    }

    /**
     * Compares this vehicle to another vehicle primarily by final price,
     * then alphabetically by brand and model.
     *
     * @param other the other {@link Vehicle} to compare to
     * @return a negative integer, zero, or a positive integer as this vehicle
     *         is less than, equal to, or greater than {@code other}
     */
    @Override
    public int compareTo(Vehicle other) {
        LOGGER.info("Comparing " + brand + " " + model + " with " + other.brand + " " + other.model);
        int priceCmp = Integer.compare(this.getFinalPrice(), other.getFinalPrice());
        if (priceCmp != 0) return priceCmp;
        int brandCmp = this.brand.compareTo(other.brand);
        if (brandCmp != 0) return brandCmp;
        return this.model.compareTo(other.model);
    }

    /**
     * Returns a formatted summary string of the vehicle.
     *
     * @return formatted vehicle description
     */
    @Override
    public String toString() {
        LOGGER.info("Formatting toString() for " + brand + " " + model);
        return String.format("%s %s (%s) | Age: %d yrs | Km: %.0f | Avg Km/Yr: %.1f | Final Price: %d",
                brand, model, fuelType, age, km, averageKmPerYear(), getFinalPrice());
    }
}
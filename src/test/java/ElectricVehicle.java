import java.util.logging.Logger;

/**
 * Represents an electric vehicle in the dealership inventory, extending {@link Vehicle}
 * and implementing {@link ElectricInterface}.
 */
public class ElectricVehicle extends Vehicle implements ElectricInterface {
    private static final Logger LOGGER = AppLogger.getLogger();

    private int batteryCapacity;
    private boolean hasHeatPump;

    /**
     * Constructs a new {@code ElectricVehicle} with battery and heat pump specifications.
     *
     * @param brand           the manufacturer brand name
     * @param model           the model name
     * @param basePrice       the initial base price
     * @param age             the age in years
     * @param km              the total kilometers driven
     * @param batteryCapacity the battery capacity in kWh
     * @param hasHeatPump     {@code true} if equipped with a heat pump, {@code false} otherwise
     */
    public ElectricVehicle(String brand, String model, double basePrice, int age, double km,
                           int batteryCapacity, boolean hasHeatPump) {
        super(brand, model, basePrice, age, km, FuelType.HYBRID);
        LOGGER.info("Creating ElectricVehicle: " + brand + " " + model + " (" + batteryCapacity + " kWh)");
        this.batteryCapacity = batteryCapacity;
        this.hasHeatPump = hasHeatPump;
    }

    /**
     * Returns the battery capacity in kilowatt-hours (kWh).
     *
     * @return battery capacity in kWh
     */
    public int getBatteryCapacity() {
        LOGGER.info("Called getBatteryCapacity() for " + brand + " " + model);
        return batteryCapacity;
    }

    /**
     * Sets the battery capacity in kilowatt-hours (kWh).
     *
     * @param batteryCapacity the new battery capacity in kWh
     */
    public void setBatteryCapacity(int batteryCapacity) {
        LOGGER.info("Called setBatteryCapacity(" + batteryCapacity + ") for " + brand + " " + model);
        this.batteryCapacity = batteryCapacity;
    }

    /**
     * Indicates whether the electric vehicle has a heat pump installed.
     *
     * @return {@code true} if a heat pump is present; {@code false} otherwise
     */
    public boolean isHasHeatPump() {
        LOGGER.info("Called isHasHeatPump() for " + brand + " " + model);
        return hasHeatPump;
    }

    /**
     * Updates whether the electric vehicle has a heat pump installed.
     *
     * @param hasHeatPump {@code true} to enable heat pump flag; {@code false} otherwise
     */
    public void setHasHeatPump(boolean hasHeatPump) {
        LOGGER.info("Called setHasHeatPump(" + hasHeatPump + ") for " + brand + " " + model);
        this.hasHeatPump = hasHeatPump;
    }

    /**
     * Calculates the final price of the electric vehicle, adding a 10% premium if
     * {@code batteryCapacity >= 60} kWh and a 5% premium if equipped with a heat pump.
     *
     * @return the rounded final price
     */
    @Override
    public int getFinalPrice() {
        LOGGER.info("Calculating final price for ElectricVehicle: " + brand + " " + model);
        double price = super.getFinalPrice();
        if (batteryCapacity >= 60) {
            price *= 1.10;
        }
        if (hasHeatPump) {
            price *= 1.05;
        }
        return (int) Math.round(price);
    }

    /**
     * Checks if another vehicle is an {@link ElectricVehicle} with a battery capacity
     * within 5 kWh of this vehicle.
     *
     * @param other the vehicle to compare against
     * @return {@code true} if both are electric vehicles within 5 kWh capacity; {@code false} otherwise
     */
    @Override
    public boolean hasSameRangeCategory(Vehicle other) {
        LOGGER.info("Checking same range category for " + brand + " " + model);
        if (other instanceof ElectricVehicle ev) {
            return Math.abs(this.batteryCapacity - ev.batteryCapacity) <= 5;
        }
        return false;
    }

    /**
     * Calculates the estimated battery replacement/component cost share at 25,000 per kWh.
     *
     * @return battery cost share
     */
    @Override
    public int batteryCostShare() {
        LOGGER.info("Calculating battery cost share for " + brand + " " + model);
        return batteryCapacity * 25000;
    }

    /**
     * Returns a formatted summary string including battery capacity and heat pump status.
     *
     * @return formatted electric vehicle description
     */
    @Override
    public String toString() {
        LOGGER.info("Formatting toString() for ElectricVehicle: " + brand + " " + model);
        return super.toString() + String.format(" | Battery: %d kWh | Heat Pump: %s",
                batteryCapacity, hasHeatPump ? "Yes" : "No");
    }
}
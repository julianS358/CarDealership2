/**
 * Defines electric-vehicle-specific comparison and battery valuation methods.
 */
public interface ElectricInterface {

    /**
     * Checks whether this electric vehicle falls within the same range category
     * (within 5 kWh battery capacity) as another vehicle.
     *
     * @param other the vehicle to compare against
     * @return {@code true} if {@code other} is an {@link ElectricVehicle} with a battery
     *         capacity difference of at most 5 kWh; {@code false} otherwise
     */
    boolean hasSameRangeCategory(Vehicle other);

    /**
     * Computes the estimated cost share of the vehicle's battery pack.
     *
     * @return the battery cost share in HUF
     */
    int batteryCostShare();
}
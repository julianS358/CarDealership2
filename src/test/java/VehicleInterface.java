/**
 * Defines core pricing, mileage, and formatting operations for a vehicle.
 */
public interface VehicleInterface {

    /**
     * Applies a percentage discount to the vehicle's base price.
     *
     * @param percentage the discount percentage to subtract (e.g., 10 for 10%)
     */
    void applyDiscount(int percentage);

    /**
     * Calculates the final selling price of the vehicle after depreciation and fuel adjustments.
     *
     * @return the rounded final price in HUF
     */
    int getFinalPrice();

    /**
     * Calculates the average kilometers driven per year of the vehicle's age.
     *
     * @return average annual kilometers, or total kilometers if age is 0
     */
    double averageKmPerYear();

    /**
     * Returns a human-readable summary of the vehicle's attributes and pricing.
     *
     * @return formatted string describing the vehicle
     */
    @Override
    String toString();
}
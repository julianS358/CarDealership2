import java.io.*;
import java.util.*;

public class Dealership {
    private TreeSet<Vehicle> inventory = new TreeSet<>();

    public void loadVehicles(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            loadFallbackData();
            return;
        }
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("#");
                String type = parts[0];
                String[] brandModel = parts[1].split(" ", 2);
                String brand = brandModel[0];
                String model = brandModel.length > 1 ? brandModel[1] : "";
                double basePrice = Double.parseDouble(parts[2]);
                int age = Integer.parseInt(parts[3]);
                double km = Double.parseDouble(parts[4]);
                FuelType fuel = FuelType.valueOf(parts[5]);

                if (type.equalsIgnoreCase("ELECTRIC")) {
                    int battery = Integer.parseInt(parts[6]);
                    boolean heatPump = parts[7].equalsIgnoreCase("yes");
                    inventory.add(new ElectricVehicle(brand, model, basePrice, age, km, battery, heatPump));
                } else {
                    inventory.add(new Vehicle(brand, model, basePrice, age, km, fuel));
                }
            }
        } catch (Exception e) {
            loadFallbackData();
        }
    }

    private void loadFallbackData() {
        inventory.add(new Vehicle("Toyota", "Corolla", 5500000, 4, 75000, FuelType.HYBRID));
        inventory.add(new ElectricVehicle("Tesla", "Model 3", 11500000, 2, 38000, 75, true));
    }

    public static void main(String[] args) {
        Dealership dealership = new Dealership();
        dealership.loadVehicles("vehicles.txt");
        TreeSet<Vehicle> fleet = dealership.inventory;

        StringBuilder out = new StringBuilder();

        // 1. Fleet Average Mileage
        double avgKm = fleet.stream().mapToDouble(Vehicle::getKm).average().orElse(0.0);
        out.append(String.format("1. Fleet Average Mileage: %.2f km%n", avgKm));

        // 2. Cheapest Vehicle
        Vehicle cheapest = fleet.first();
        out.append("2. Cheapest Vehicle: ").append(cheapest).append("\n");

        // 3. Top Electric Vehicle
        ElectricVehicle topEv = fleet.stream()
                .filter(v -> v instanceof ElectricVehicle)
                .map(v -> (ElectricVehicle) v)
                .max(Comparator.comparingInt(Vehicle::getFinalPrice))
                .orElse(null);
        if (topEv != null) {
            out.append(String.format("3. Top Electric Vehicle: %s %s | Battery: %d kWh | Avg Annual Km: %.1f%n",
                    topEv.getBrand(), topEv.getModel(), topEv.getBatteryCapacity(), topEv.averageKmPerYear()));
        }

        // 4. Total Fleet Inventory Value
        long totalValue = fleet.stream().mapToLong(Vehicle::getFinalPrice).sum();
        out.append("4. Total Fleet Inventory Value: ").append(totalValue).append("\n");

        // 5. Filtered Hybrid Inventory
        double avgPrice = fleet.stream().mapToInt(Vehicle::getFinalPrice).average().orElse(0.0);
        out.append("5. Filtered Hybrid Inventory (<= Avg Price ").append(String.format("%.0f", avgPrice)).append("):\n");
        for (Vehicle v : fleet) {
            if (v.getFuelType() == FuelType.HYBRID && v.getFinalPrice() <= avgPrice) {
                out.append("   - ").append(v).append("\n");
            }
        }

        // 6. Young Inventory Count
        long youngCount = fleet.stream().filter(v -> v.getAge() < 5).count();
        out.append("6. Young Inventory Count (age < 5): ").append(youngCount).append("\n");

        // 7. Discount Simulation
        Vehicle target = fleet.last();
        target.applyDiscount(10);
        out.append(String.format("7. Discount Simulation (10%% off %s %s): Updated Final Price = %d%n",
                target.getBrand(), target.getModel(), target.getFinalPrice()));

        System.out.print(out.toString());

        try (PrintWriter pw = new PrintWriter("outputDealership.txt")) {
            pw.print(out.toString());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
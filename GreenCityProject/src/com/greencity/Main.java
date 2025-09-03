package com.greencity;

import java.util.*;

public class Main {

	// Sample dataset (25 devices)
		public static List<Device> getDevices() {
			List<Device> devices = new ArrayList<>();

			devices.add(new Device("Smart LED Lighting", 13684, 746, 3, "Lighting"));
			devices.add(new Device("Solar Water Heater", 3034, 511, 4, "Heating"));
			devices.add(new Device("Energy Star Refrigerator", 3241, 868, 5, "Cooling"));
			devices.add(new Device("Smart Thermostat", 23253, 2396, 3, "HVAC"));
			devices.add(new Device("Low-flow Showerhead", 13615, 2707, 5, "Water"));
			devices.add(new Device("Double-glazed Window", 8842, 784, 4, "Insulation"));
			devices.add(new Device("Heat Pump", 22477, 2535, 4, "Heating"));
			devices.add(new Device("High-efficiency Boiler", 12934, 1098, 5, "Heating"));
			devices.add(new Device("Motion Sensor Lights", 3441, 522, 4, "Lighting"));
			devices.add(new Device("Ceiling Fan", 3927, 748, 3, "Cooling"));
			devices.add(new Device("Electric Vehicle Charger", 10234, 1823, 4, "Charging"));
			devices.add(new Device("Solar Panel Kit", 18324, 2661, 5, "Solar"));
			devices.add(new Device("Induction Cooktop", 11642, 942, 3, "Kitchen"));
			devices.add(new Device("Smart Power Strip", 3486, 471, 4, "Power"));
			devices.add(new Device("High-efficiency Washing Machine", 9451, 1291, 5, "Appliance"));
			devices.add(new Device("Rainwater Harvesting System", 15734, 1744, 5, "Water"));
			devices.add(new Device("Smart HVAC System", 22110, 2489, 5, "HVAC"));
			devices.add(new Device("LED Street Lamp", 15278, 1688, 3, "Lighting"));
			devices.add(new Device("Battery Energy Storage", 21034, 2423, 4, "Energy Storage"));
			devices.add(new Device("Wind Turbine (Small)", 19223, 2652, 5, "Renewable"));
			devices.add(new Device("Smart Water Meter", 4684, 658, 4, "Water"));
			devices.add(new Device("Geothermal Heat Pump", 24783, 2924, 5, "Heating"));
			devices.add(new Device("Building Insulation", 12342, 1378, 4, "Insulation"));
			devices.add(new Device("Low-E Glass Windows", 8435, 813, 3, "Windows"));
			devices.add(new Device("Air Purifier (HEPA)", 7321, 679, 3, "Air Quality"));

			return devices;
		}
		
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Get budget from user
		System.out.print("Enter the available budget (₺): ");
		int budget = scanner.nextInt();

		// Load device dataset
		List<Device> devices = getDevices();

		// Solve the knapsack optimization problem
		List<Device> selected = KnapsackSolver.solve(devices, budget);

		// Prepare result variables
		int totalCost = 0;
		int totalSaving = 0;
		int totalScore = 0;

		// Print selected devices in formatted table
		System.out.println("\n--- Selected Devices ---");
		System.out.printf("%-30s %-10s %-20s %-10s\n", "Device Name", "Cost(₺)", "Energy Saving (kWh)", "Score");
		System.out.println("------------------------------------------------------------------------");

		for (Device d : selected) {
			System.out.printf("%-30s %-10d %-20d %-10d\n", d.name, d.cost, d.energySaving, d.sustainabilityScore);
			totalCost += d.cost;
			totalSaving += d.energySaving;
			totalScore += d.getValue();
		}

		// Display summary
		System.out.println("------------------------------------------------------------------------");
		System.out.printf("%-30s %-10d %-20d %-10d\n", "TOTAL", totalCost, totalSaving, totalScore);
	}

	
}

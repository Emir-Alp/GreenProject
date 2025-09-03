package com.greencity;

//Class representing an energy-efficient device
public class Device {
	public String name;
	public int cost;
	public int energySaving;
	public int sustainabilityScore;
	public String catagory;

	// Constructor
	public Device(String name, int cost, int energySaving, int sustainabilityScore, String catagory) {
		this.name = name;
		this.cost = cost;
		this.energySaving = energySaving;
		this.sustainabilityScore = sustainabilityScore;
		this.catagory = catagory;

	}

	// Calculate value = sustainabilityScore × energy saving
	public int getValue() {
		return sustainabilityScore * energySaving;
	}

	// String representation for debugging (not used in formatted output)
	@Override
	public String toString() {
		return name + " | Cost: ₺" + cost + " | Energy Saving: " + energySaving + " kWh | Score: "
				+ sustainabilityScore;
	}

}

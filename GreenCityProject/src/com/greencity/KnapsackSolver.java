package com.greencity;

import java.util.*;

// Class to solve the 0-1 Knapsack problem using a greedy strategy
public class KnapsackSolver {

    // Greedy algorithm based on value-to-cost ratio
    public static List<Device> solve(List<Device> devices, int budget) {
        // Sort devices by (sustainabilityScore × energySaving) / cost ratio in descending order
        devices.sort((a, b) -> {
            double ratioA = (double) a.getValue() / a.cost;
            double ratioB = (double) b.getValue() / b.cost;
            return Double.compare(ratioB, ratioA);
        });

        List<Device> selected = new ArrayList<>();
        int totalCost = 0;

        // Greedily select devices until budget is exhausted
        for (Device d : devices) {
            if (totalCost + d.cost <= budget) {
                selected.add(d);
                totalCost += d.cost;
            }
        }

        return selected;
    }
}

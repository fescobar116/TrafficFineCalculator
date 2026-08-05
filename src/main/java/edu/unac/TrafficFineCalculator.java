package edu.unac;

import java.util.HashMap;
import java.util.Map;

public class TrafficFineCalculator {
    private static final double UVB_VALUE = 12110;
    private static final Map<String, TrafficFineCategory> categoryUVBMap = new HashMap<>();

    public static double calculateAmountToPay(String category, int payDays, boolean courseMade){
        getCategories();

        TrafficFineCategory trafficFineCategory = categoryUVBMap.get(category);

        double discount = 0;
        if (courseMade && trafficFineCategory.isDiscountAvailable()){
            if (payDays <= 20)
                discount = 0.25;
            if (payDays <= 5)
                discount = 0.5;
        }

        return trafficFineCategory.getUVBBase() * UVB_VALUE * (1 - discount);
    }

    private static void getCategories(){
        categoryUVBMap.put("A", new TrafficFineCategory("A", 13.95));
        categoryUVBMap.put("B", new TrafficFineCategory("B", 27.86));
        categoryUVBMap.put("C", new TrafficFineCategory("C", 52.29));
        categoryUVBMap.put("D", new TrafficFineCategory("D", 104.55));
        categoryUVBMap.put("E", new TrafficFineCategory("E", 156.84));
        categoryUVBMap.put("F", new TrafficFineCategory("F", 3.50));
        categoryUVBMap.put("G", new TrafficFineCategory("G", 17.43, false));
        categoryUVBMap.put("H", new TrafficFineCategory("H", 17.43, false));
        categoryUVBMap.put("I", new TrafficFineCategory("I", 34.86));
        categoryUVBMap.put("Alcoholism", new TrafficFineCategory("Alcoholism", 360.0, false));
    }
}

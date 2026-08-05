package edu.unac;

public class TrafficFineCategory {
    private String category;
    private double UVBBase;
    private boolean discountAvailable;

    public TrafficFineCategory(String category, double UVBBase, boolean discountAvailable) {
        this.category = category;
        this.UVBBase = UVBBase;
        this.discountAvailable = discountAvailable;
    }

    public TrafficFineCategory(String category, double UVBBase) {
        this.category = category;
        this.UVBBase = UVBBase;
        this.discountAvailable = true;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getUVBBase() {
        return UVBBase;
    }

    public void setUVBBase(double UVBBase) {
        this.UVBBase = UVBBase;
    }

    public boolean isDiscountAvailable() {
        return discountAvailable;
    }

    public void setDiscountAvailable(boolean discountAvailable) {
        this.discountAvailable = discountAvailable;
    }
}

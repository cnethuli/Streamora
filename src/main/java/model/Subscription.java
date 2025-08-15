package model;

public class Subscription {
    private int id;
    private String planName;
    private double price;
    private int durationMonths;
    private String description;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
package com.example.prjtt.model;

public class Product {
    private int id;
    private int categoryId;
    private String name;
    private String description;
    private double priceBuy;
    private double priceSale;
    private byte[] thumbnail;
    private String categoryName;

    public Product() {}

    public Product(int id, int categoryId, String name, String description, double priceBuy, double priceSale, byte[] thumbnail) {
        this.id = id;
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.priceBuy = priceBuy;
        this.priceSale = priceSale;
        this.thumbnail = thumbnail;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPriceBuy() { return priceBuy; }
    public void setPriceBuy(double priceBuy) { this.priceBuy = priceBuy; }

    public double getPriceSale() { return priceSale; }
    public void setPriceSale(double priceSale) { this.priceSale = priceSale; }

    public byte[] getThumbnail() { return thumbnail; }
    public void setThumbnail(byte[] thumbnail) { this.thumbnail = thumbnail; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
}

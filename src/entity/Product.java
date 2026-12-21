package entity;

public class Product {
    private String id;
    private String name;
    private double price;
    private int categoryId;
    private boolean status;

    public Product() {
    }

    public Product(String id, String name, double price, int categoryId, boolean status) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("| %-6s | %-25s | %12.2f | %-8d | %-12s |",
                id, name, price, categoryId, status ? "Dang ban" : "Ngung ban");
    }
}

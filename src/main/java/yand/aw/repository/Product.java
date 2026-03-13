package yand.aw.repository;

public class Product {

    public int id;
    public String name;
    public String code;
    private Double price;

    public Product() {};

    public Product(int id, String name, String code, Double price) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.setPrice(price);
    }

    @Override
    public String toString() {
        return String.format("Product: %s, code: %s", name, code);
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

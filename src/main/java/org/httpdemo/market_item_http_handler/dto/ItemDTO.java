package org.httpdemo.market_item_http_handler.dto;


import java.util.Objects;

public class ItemDTO {
    private int id;
    private String name;
    private int quantity;
    private boolean isAvailable;
    private double price;

    public ItemDTO() {
    }

    public ItemDTO(int id, String name, int quantity, boolean isAvailable, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.isAvailable = isAvailable;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemDTO itemDTO)) return false;
        return id == itemDTO.id && quantity == itemDTO.quantity && isAvailable == itemDTO.isAvailable && Double.compare(price, itemDTO.price) == 0 && Objects.equals(name, itemDTO.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, quantity, isAvailable, price);
    }

    @Override
    public String toString() {
        return "ItemDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", isAvailable=" + isAvailable +
                ", price=" + price +
                '}';
    }
}

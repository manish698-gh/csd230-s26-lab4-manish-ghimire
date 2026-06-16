package app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public abstract class SportEquipmentEntity extends ProductEntity {

    @Column(name = "brand")
    private String brand;

    @Column(name = "item_condition")
    private String condition;

    // Default constructor (required by JPA)
    public SportEquipmentEntity() {}

    // Parameterized constructor
    public SportEquipmentEntity(String brand, String condition, String productId, Double price) {
        super(productId, price);
        this.brand = brand;
        this.condition = condition;
    }

    // Getters and Setters
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    @Override
    public String toString() {
        return "SportEquipmentEntity{" +
                "brand='" + brand + '\'' +
                ", condition='" + condition + '\'' +
                '}';
    }
}
package app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("FOOTBALL")
public class FootballEntity extends SportEquipmentEntity {

    @Column(name = "size")
    private String size;

    @Column(name = "material")
    private String material;

    // Default constructor (required by JPA)
    public FootballEntity() {
        super();
    }

    // Parameterized constructor
    public FootballEntity(String size, String material, String brand, String condition, String productId, Double price) {
        super(brand, condition, productId, price);
        this.size = size;
        this.material = material;
    }

    // Getters and Setters
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    // Business method - NO @Override annotation
    public void sellItem() {
        System.out.println("Selling Football: " + getBrand() + " | Price: " + getPrice());
    }

    @Override
    public String toString() {
        return "FootballEntity{" +
                "size='" + size + '\'' +
                ", material='" + material + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", condition='" + getCondition() + '\'' +
                ", price=" + getPrice() +
                ", quantity=" + getQuantity() +
                '}';
    }
}
package app.entities;

import jakarta.persistence.Entity;
import java.util.Objects;

@Entity
public class TicketEntity extends ProductEntity {

    private String name;
    private Double price;

    // Default constructor (required by JPA)
    public TicketEntity() {
        super();
    }

    // Parameterized constructor
    public TicketEntity(String name, Double price) {
        super();
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void sellItem() {
        System.out.println("Selling Ticket: " + name + " | Price: " + price);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TicketEntity that = (TicketEntity) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name, price);
    }

    @Override
    public String toString() {
        return "TicketEntity{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
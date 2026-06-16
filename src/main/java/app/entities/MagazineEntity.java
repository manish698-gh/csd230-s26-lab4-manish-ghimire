package app.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@DiscriminatorValue("MAGAZINE")
public class MagazineEntity extends PublicationEntity {

    private int orderQty;
    private LocalDateTime currentIssue;

    // Default constructor (required by JPA)
    public MagazineEntity() {
        super();
        this.currentIssue = LocalDateTime.now();
    }

    // Parameterized constructor
    public MagazineEntity(int orderQty, LocalDateTime currentIssue, String title, Double price, Integer copies) {
        super(title, price, copies);
        this.orderQty = orderQty;
        this.currentIssue = currentIssue;
    }

    // Getters and Setters
    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public LocalDateTime getCurrentIssue() {
        return currentIssue;
    }

    public void setCurrentIssue(LocalDateTime currentIssue) {
        this.currentIssue = currentIssue;
    }

    // REMOVED @Override - This method does NOT override anything from parent
    // If you want to keep it, remove the @Override annotation
    public void sellItem() {
        System.out.println("Selling Magazine: " + getTitle() + " | Price: " + getPrice());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MagazineEntity that = (MagazineEntity) o;
        return orderQty == that.orderQty && Objects.equals(currentIssue, that.currentIssue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), orderQty, currentIssue);
    }

    @Override
    public String toString() {
        return "MagazineEntity{" +
                "orderQty=" + orderQty +
                ", currentIssue=" + currentIssue +
                "} " + super.toString();
    }
}
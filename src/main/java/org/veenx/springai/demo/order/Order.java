package org.veenx.springai.demo.order;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
@jakarta.persistence.Table(name = "orders")
public class Order {

    @Id
    private String orderNumber;

    private String product;
    private String status;
    private LocalDate orderDate;
    private LocalDate estimatedDelivery;
    private String customerEmail;

    protected Order() {
        // JPA
    }

    public Order(String orderNumber, String product, String status,
                 LocalDate orderDate, LocalDate estimatedDelivery, String customerEmail) {
        this.orderNumber = orderNumber;
        this.product = product;
        this.status = status;
        this.orderDate = orderDate;
        this.estimatedDelivery = estimatedDelivery;
        this.customerEmail = customerEmail;
    }

    public String getOrderNumber() { return orderNumber; }
    public String getProduct() { return product; }
    public String getStatus() { return status; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getEstimatedDelivery() { return estimatedDelivery; }
    public String getCustomerEmail() { return customerEmail; }
}

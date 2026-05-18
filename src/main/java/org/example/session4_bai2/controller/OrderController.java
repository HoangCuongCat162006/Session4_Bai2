package org.example.session4_bai2.controller;


import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    static class Order {

        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        public Order() {
        }

        public Order(String orderId,
                     String customerName,
                     String address,
                     String productId,
                     int quantity) {

            this.orderId = orderId;
            this.customerName = customerName;
            this.address = address;
            this.productId = productId;
            this.quantity = quantity;
        }

        // Getter cho orderId
        public String getOrderId() {
            return orderId;
        }

        // Setter cho orderId
        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        // Getter cho customerName
        public String getCustomerName() {
            return customerName;
        }

        // Setter cho customerName
        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        // Getter cho address
        public String getAddress() {
            return address;
        }

        // Setter cho address
        public void setAddress(String address) {
            this.address = address;
        }

        // Getter cho productId
        public String getProductId() {
            return productId;
        }

        // Setter cho productId
        public void setProductId(String productId) {
            this.productId = productId;
        }

        // Getter cho quantity
        public int getQuantity() {
            return quantity;
        }

        // Setter cho quantity
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    // Hàm tạo đơn hàng mới
    @PostMapping
    public Order createOrder(@RequestBody Order order) {

        // Sinh UUID tự động cho orderId
        order.setOrderId(UUID.randomUUID().toString());

        return order;
    }
}

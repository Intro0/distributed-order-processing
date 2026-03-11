package com.example.order_base_domains;

public class OrderEvent {
    private String name;
    private String status;

    public OrderEvent() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "OrderEvent{name='" + name + "', status='" + status + "'}";
    }
}

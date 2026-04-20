package com.project.si.bdd.service;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ShippingService {

    public String scheduleShipment(String productId, Integer quantity) {
        return "Shipment scheduled for product=" + productId + ", qty=" + quantity;
    }
}

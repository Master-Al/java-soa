package com.project.si.bdd.service;

import com.project.si.bdd.dto.OrderRequest;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventoryService {

    public boolean reserve(OrderRequest request) {
        return request.getQuantity() <= 10;
    }
}

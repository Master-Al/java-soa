package com.project.si.bdd.service;

import com.project.si.bdd.dto.OrderRequest;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PaymentService {

    public boolean charge(OrderRequest request) {
        return true;
    }
}

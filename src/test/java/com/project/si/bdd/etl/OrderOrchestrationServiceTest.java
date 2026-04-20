package com.project.si.bdd.etl;

import com.project.si.bdd.dto.OrderRequest;
import com.project.si.bdd.dto.OrderResponse;
import com.project.si.bdd.service.OrderOrchestrationService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class OrderOrchestrationServiceTest {

    @Inject
    OrderOrchestrationService service;

    @Test
    void shouldCreateOrderSuccessfully() {
        OrderResponse response = service.createOrder(new OrderRequest("C001", "P100", 2));
        assertEquals("SUCCESS", response.getStatus());
        assertNotNull(response.getOrderId());
    }

    @Test
    void shouldRejectInvalidQuantity() {
        OrderResponse response = service.createOrder(new OrderRequest("C001", "P100", 0));
        assertEquals("FAILED", response.getStatus());
        assertEquals("Quantity must be greater than zero", response.getMessage());
    }
}
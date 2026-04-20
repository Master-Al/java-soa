package com.project.si.bdd.processor;

import com.project.si.bdd.dto.OrderRequest;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

@ApplicationScoped
public class OrderValidationProcessor implements Processor {

    @Override
    public void process(Exchange exchange) {
        OrderRequest request = exchange.getIn().getBody(OrderRequest.class);

        if (request == null) {
            throw new IllegalArgumentException("Order request must not be null");
        }
        if (request.getCustomerId() == null || request.getCustomerId().isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (request.getProductId() == null || request.getProductId().isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }
        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}

package com.project.si.bdd.service;

import com.project.si.bdd.dto.OrderRequest;
import com.project.si.bdd.dto.OrderResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.camel.ProducerTemplate;

@ApplicationScoped
public class OrderOrchestrationService {

    @Inject
    ProducerTemplate producerTemplate;

    public OrderResponse createOrder(OrderRequest request) {
        return producerTemplate.requestBody("direct:createOrder", request, OrderResponse.class);
    }
}

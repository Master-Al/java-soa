package com.project.si.bdd.api;

import com.project.si.bdd.dto.CreateOrderRequest;
import com.project.si.bdd.dto.OrderRequest;
import com.project.si.bdd.dto.OrderResponse;
import com.project.si.bdd.service.OrderOrchestrationService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Query;

@GraphQLApi
@ApplicationScoped
public class OrderGraphQLResource {

    @Inject
    OrderOrchestrationService orderOrchestrationService;

    @Query("health")
    public String health() {
        return "OK";
    }

    @Mutation("createOrder")
    public OrderResponse createOrder(CreateOrderRequest input) {
        OrderRequest request = new OrderRequest(
            input.customerId,
            input.productId,
            input.quantity
        );
        return orderOrchestrationService.createOrder(request);
    }
}

package com.project.si.bdd.route;

import com.project.si.bdd.dto.OrderRequest;
import com.project.si.bdd.dto.OrderResponse;
import com.project.si.bdd.processor.OrderValidationProcessor;
import com.project.si.bdd.service.InventoryService;
import com.project.si.bdd.service.PaymentService;
import com.project.si.bdd.service.ShippingService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;

import java.util.UUID;

@ApplicationScoped
public class OrderRoute extends RouteBuilder {

    @Inject
    OrderValidationProcessor validationProcessor;

    @Inject
    InventoryService inventoryService;

    @Inject
    PaymentService paymentService;

    @Inject
    ShippingService shippingService;

    @Override
    public void configure() {

        onException(IllegalArgumentException.class)
            .handled(true)
            .process(exchange -> {
                Exception ex = exchange.getProperty(Exchange.EXCEPTION_CAUGHT, Exception.class);
                exchange.getMessage().setBody(
                    new OrderResponse(null, "FAILED", ex.getMessage())
                );
            });

        from("direct:createOrder")
            .routeId("create-order-route")
            .process(validationProcessor)
            .process(exchange -> {
                OrderRequest request = exchange.getIn().getBody(OrderRequest.class);

                boolean inventoryReserved = inventoryService.reserve(request);
                if (!inventoryReserved) {
                    exchange.getMessage().setBody(
                        new OrderResponse(null, "FAILED", "Insufficient inventory")
                    );
                    exchange.setProperty("stopRoute", true);
                }
            })
            .choice()
                .when(exchangeProperty("stopRoute").isEqualTo(true))
                    .stop()
                .otherwise()
                    .process(exchange -> {
                        OrderRequest request = exchange.getIn().getBody(OrderRequest.class);
                        boolean paymentCharged = paymentService.charge(request);
                        if (!paymentCharged) {
                            exchange.getMessage().setBody(
                                new OrderResponse(null, "FAILED", "Payment rejected")
                            );
                            exchange.setProperty("stopRoute", true);
                        }
                    })
            .end()
            .choice()
                .when(exchangeProperty("stopRoute").isEqualTo(true))
                    .stop()
                .otherwise()
                    .process(exchange -> {
                        OrderRequest request = exchange.getIn().getBody(OrderRequest.class);
                        String shipmentMessage = shippingService.scheduleShipment(
                            request.getProductId(),
                            request.getQuantity()
                        );

                        exchange.getMessage().setBody(
                            new OrderResponse(
                                UUID.randomUUID().toString(),
                                "SUCCESS",
                                shipmentMessage
                            )
                        );
                    })
            .end();
    }
}

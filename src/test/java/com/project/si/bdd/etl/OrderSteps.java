package com.project.si.bdd.etl;

import com.project.si.bdd.dto.OrderRequest;
import com.project.si.bdd.dto.OrderResponse;
import com.project.si.bdd.service.OrderOrchestrationService;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.quarkiverse.cucumber.ScenarioScope;
import jakarta.inject.Inject;

import static org.junit.jupiter.api.Assertions.*;

@ScenarioScope
public class OrderSteps {

    @Inject
    OrderOrchestrationService service;

    private String customerId;
    private String productId;
    private Integer quantity;
    private OrderResponse response;

    @Given("an order request with customerId {string}, productId {string}, quantity {int}")
    public void anOrderRequest(String customerId, String productId, Integer quantity) {
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
    }

    @When("the client submits the order mutation")
    public void submitOrderMutation() {
        response = service.createOrder(
            new OrderRequest(customerId, productId, quantity)
        );
    }

    @Then("the response status should be {string}")
    public void responseStatusShouldBe(String expectedStatus) {
        assertEquals(expectedStatus, response.getStatus());
    }

    @And("the response should contain a generated orderId")
    public void responseShouldContainOrderId() {
        assertNotNull(response.getOrderId());
    }

    @And("the response message should be {string}")
    public void responseMessageShouldBe(String expectedMessage) {
        assertEquals(expectedMessage, response.getMessage());
    }
}

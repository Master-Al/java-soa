Feature: Order processing through SOA route

  Scenario: Successfully create an order
    Given an order request with customerId "C001", productId "P100", quantity 2
    When the client submits the order mutation
    Then the response status should be "SUCCESS"
    And the response should contain a generated orderId

  Scenario: Reject order when quantity is invalid
    Given an order request with customerId "C001", productId "P100", quantity 0
    When the client submits the order mutation
    Then the response status should be "FAILED"
    And the response message should be "Quantity must be greater than zero"
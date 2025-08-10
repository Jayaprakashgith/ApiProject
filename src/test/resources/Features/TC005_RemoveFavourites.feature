
Feature: Remove Favourites

  Scenario: Get User logtoken from login endpoint
    Given User add header
    When User add basic authentication for login
    And User send "POST" request for login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body firstName present as "Jaya" and get the logtoken saved

  Scenario: Verify User remove products to favourites through api
    Given User add header and bearer authorization for accessing manage Favourite List endpoints
    When User add request body for manage favourites list
    And User send "POST" request for manage favourites List endpoint
    Then User should verify the status code is 200
    And User should verify the manage favourites List response message matches "Product removed from your favourites"

  Scenario: Verify User not seeing products are in Favourite List through api
    Given User add header and bearer authorization for accessing get Favourite List endpoints
    When User send "GET" request for favourite List endpoint
    Then User should verify the status code is 400
    And User should verify the no product favourite List response message matches "No favorites found"

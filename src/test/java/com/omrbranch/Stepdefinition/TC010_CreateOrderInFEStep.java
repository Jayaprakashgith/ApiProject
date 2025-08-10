package com.omrbranch.Stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC010_CreateOrderInFEStep {

	@Given("User is on the OMR Branch hotel page")
	public void user_is_on_the_omr_branch_hotel_page() {
	
	}
	
	@When("User should login {string},{string}")
	public void user_should_login(String string, String string2) {

	}
	
	@Then("User should verify success message after login {string}")
	public void user_should_verify_success_message_after_login(String string) {

	}
	
	@When("User enter search keyword {string} for product")
	public void user_enter_search_keyword_for_product(String string) {

	}
	
	@When("User select the product name contains {string} from the product list")
	public void user_select_the_product_name_contains_from_the_product_list(String string) {

	}
	
	@When("User added the product to cart")
	public void user_added_the_product_to_cart() {

	}
	
	@When("User add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},and {string}")
	public void user_add_new_address_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {

	}
	
	@When("User enter payment details, procced with card type {string}")
	public void user_enter_payment_details_procced_with_card_type(String string, io.cucumber.datatable.DataTable dataTable) {
	
	}
	
	@Then("User should verify order placed success message contains {string} and save Order number")
	public void user_should_verify_order_placed_success_message_contains_and_save_order_number(String string) {

	}

	@Given("User add header and bearer authorization for accessing get all the Order endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_get_all_the_order_endpoints() {
	
	}
	
	@When("User send {string} request for get all order endpoint")
	public void user_send_request_for_get_all_order_endpoint(String string) {

	}
	
	@Then("User should verify the get all order response message matches {string} and save the order id")
	public void user_should_verify_the_get_all_order_response_message_matches_and_save_the_order_id(String string) {

	}

	@When("User pass order id as query param")
	public void user_pass_order_id_as_query_param() {

	}
	
	@When("User send {string} request for get specific order endpoint")
	public void user_send_request_for_get_specific_order_endpoint(String string) {

	}
	
	@Then("User should verify the get all order response message matches {string} and verify the product name {string}")
	public void user_should_verify_the_get_all_order_response_message_matches_and_verify_the_product_name(String string, String string2) {
	
	}
}
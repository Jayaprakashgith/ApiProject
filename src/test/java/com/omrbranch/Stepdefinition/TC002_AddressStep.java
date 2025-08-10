package com.omrbranch.Stepdefinition;

import com.omrbranch.baseclass.BaseClass;
import io.cucumber.java.en.*;
/*
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.payload.address.AddressPayload;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.address.AddUserAddress_Output_Pojo;
import com.omrbranch.address.CityList_Input_Pojo;
import com.omrbranch.address.StateList_CityList;
import com.omrbranch.address.StateList_CityList_Output_Pojo;
*/

public class TC002_AddressStep extends BaseClass {
	

	@Given("User add headers for to StateList")
	public void user_add_headers_for_to_state_list() {

	}
	
	@When("User send {string} request for StateList endpoint")
	public void user_send_request_for_state_list_endpoint(String string) {

	}
	
	@Then("User should verify the stateList response message matches {string} and saved state id")
	public void user_should_verify_the_state_list_response_message_matches_and_saved_state_id(String string) {

	}
//===================================
	@Given("User add header  for to get CityList")
	public void user_add_header_for_to_get_city_list() {

	}
	
	@When("User add request body state id for  get city list")
	public void user_add_request_body_state_id_for_get_city_list() {

	}
	
	@When("User send {string} request for CityList endpoint")
	public void user_send_request_for_city_list_endpoint(String string) {

	}
	
	@Then("User verify the cityList response message matches {string} and saved city id")
	public void user_verify_the_city_list_response_message_matches_and_saved_city_id(String string) {

	}

	//==============================================

	@Given("User add header and bearer authorization for accessing address endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_address_endpoints() {
	
	}
	
	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},\"Chennai\"and {string}")
	public void user_add_request_body_for_add_new_address_chennai_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
	
	}
	
	@When("User send {string} request for addUserAddress endpoint")
	public void user_send_request_for_add_user_address_endpoint(String string) {
	
	}
	
	@Then("User should verify the addUserAddress response message matches {string} and get the address id saved")
	public void user_should_verify_the_add_user_address_response_message_matches_and_get_the_address_id_saved(String string) {

	}
//==========================================
	@When("User add request body to update new address\"<address_id>\", {string},{string},{string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_add_request_body_to_update_new_address_address_id_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
	
	}
	
	@When("User send {string} request for update addUserAddress endpoint")
	public void user_send_request_for_update_add_user_address_endpoint(String string) {
	
	}
	
	@Then("User verify the update address response message matches {string}")
	public void user_verify_the_update_address_response_message_matches(String string) {
	   
	}
//=============================================================
	@Given("User add Headers and Bearer authorization for accessing Get address endpoints")
	public void user_add_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {

	}
	
	@When("User Send {string} request for GetUserAddress endpoint")
	public void user_send_request_for_get_user_address_endpoint(String string) {

	}
	
	@Then("User verify the GetUserAddress response message matches {string}")
	public void user_verify_the_get_user_address_response_message_matches(String string) {
	
	}
//===============================================================
	
	@When("User add request body for address id")
	public void user_add_request_body_for_address_id() {
	
	}

	@When("User Send {string} request for DeleteAddress endpoint")
	public void user_send_request_for_delete_address_endpoint(String string) {
	
	}

	@Then("User verify the DeleteAddress response message matches {string}")
	public void user_verify_the_delete_address_response_message_matches(String string) {

	}
//=================================================================






	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
/*
	Response response;
	AddressPayload addpayload = new AddressPayload(); 
	
	@Given("User add headers for to StateList")
	public void user_add_headers_for_to_state_list() {
		addHeader("accept", "application/json");
	}
	
	@When("User send {string} request for StateList endpoint")
	public void user_send_request_for_state_list_endpoint(String type) {
	     
		response = addRequest(type,Endpoints.GETSTATELIST);
	     int statusCode = getStatusCode(response);
			System.out.println(statusCode);
			
		int actStatusCode = getStatusCode(response);
			TC001_LoginStep.globalData.setStatusCode(actStatusCode);
	}

@Then("User should verify the stateList response message matches {string} and saved state id")
	public void user_should_verify_the_state_list_response_message_matches_and_saved_state_id(String string) {
		
StateList_CityList_Output_Pojo stateList_Output_Pojo = response.as(StateList_CityList_Output_Pojo.class);
		
   ArrayList<StateList_CityList> stateList = stateList_Output_Pojo.getData();
		for (StateList_CityList eachStateList : stateList) {
			String stateName = eachStateList.getName();
			if (stateName.equals(string)) {
				int stateIdNum = eachStateList.getId();
				String statename = String.valueOf(stateIdNum);
				TC001_LoginStep.globalData.setStateId(statename);
				break;
			}}
		
	}
	
//================================================================================
	@Given("User add header  for to get CityList")
	public void user_add_header_for_to_get_city_list() {
	List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type","application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}
	
	@When("User add request body state id for  get city list")
	public void user_add_request_body_state_id_for_get_city_list() {
       addPayload(new CityList_Input_Pojo(TC001_LoginStep.globalData.getStateId()));
	}
	
	@When("User send {string} request for CityList endpoint")
	public void user_send_request_for_city_list_endpoint(String type) {
		response = addRequest(type, Endpoints.GETCITYLIST);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		    System.out.println(resBodyAsPrettyString);
		int actStatusCode = getStatusCode(response);
		TC001_LoginStep.globalData.setStatusCode(actStatusCode);
	}
	
	@Then("User verify the cityList response message matches {string} and saved city id")
	public void user_verify_the_city_list_response_message_matches_and_saved_city_id(String string) {
	StateList_CityList_Output_Pojo stateList_CityList_Output_Pojo = response.as(StateList_CityList_Output_Pojo.class);
		ArrayList<StateList_CityList> cityList = stateList_CityList_Output_Pojo.getData();

		// Find the city id of Yercaud
		for (StateList_CityList b : cityList) {
			String cityname = b.getName();
			if (cityname.equals(string)) {
				int cityId = b.getId();
				  System.out.println("cityId: "+cityId);
				 String cityIDname = String.valueOf(cityId);
				TC001_LoginStep.globalData.setCityId(cityIDname);
				 break;
			}}
	}

	//================================================================================	
	
	@Given("User add header and bearer authorization for accessing address endpoints")
	public void user_add_header_and_bearer_authorization_for_accessing_address_endpoints() {

	List<Header> lh = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC001_LoginStep.globalData.getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lh.add(h1);
		lh.add(h2);
		lh.add(h3);
		Headers hrd = new Headers(lh);
		addHeaders(hrd);
	}
	
	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string}and {string}")
	public void user_add_request_body_to_update_new_address_and(String first_name, String last_name, String mobile, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {

		addpayload.addUserAddresPayload(first_name, last_name, mobile, string7, TC001_LoginStep.globalData.getStateId(), TC001_LoginStep.globalData.getCityId(), 101, string8, string9, string10);
	   
	}
	
	@When("User send {string} request for addUserAddress endpoint")
	public void user_send_request_for_add_user_address_endpoint(String type) {
		
		 response = addRequest(type, "https://omrbranch.com/api/addUserAddress");
		
	}
	
	@Then("User should verify the addUserAddress response message matches {string} and get the address id saved")
	public void user_should_verify_the_add_user_address_response_message_matches_and_get_the_address_id_saved(String string) {
		
		AddUserAddress_Output_Pojo as = response.as(AddUserAddress_Output_Pojo.class);
		   int addressId = as.getAddress_id();
	 
		   TC001_LoginStep.globalData.setAddressId(addressId);
		   
		   System.out.println("addressId : "+ addressId);
	}

	//================================================================================	
	

	@When("User add request body to update new address\"<address_id>\", {string},{string},{string},{string},{string},{string},{string},{string},{string} and {string}")
	public void user_add_request_body_to_update_new_address_address_id_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
	
	}





	@When("User send {string} request for update addUserAddress endpoint")
	public void user_send_request_for_update_add_user_address_endpoint(String string) {

	}
	
	@Then("User verify the update address response message matches {string}")
	public void user_verify_the_update_address_response_message_matches(String string) {

	}

	//================================================================================	
	@Given("User add Headers and Bearer authorization for accessing Get address endpoints")
	public void user_add_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {

	}
	
	@When("User Send {string} request for GetUserAddress endpoint")
	public void user_send_request_for_get_user_address_endpoint(String string) {

	}
	
	@Then("User verify the GetUserAddress response message matches {string}")
	public void user_verify_the_get_user_address_response_message_matches(String string) {
	
	}

	@When("User add request body for address id")
	public void user_add_request_body_for_address_id() {

	}
	//================================================================================	
	@When("User Send {string} request for DeleteAddress endpoint")
	public void user_send_request_for_delete_address_endpoint(String string) {

	}
	
	@Then("User verify the DeleteAddress response message matches {string}")
	public void user_verify_the_delete_address_response_message_matches(String string) {

	}
	*/
	
}
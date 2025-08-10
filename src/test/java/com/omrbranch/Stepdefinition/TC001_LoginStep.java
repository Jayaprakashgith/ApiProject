package com.omrbranch.Stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.login.BasicAuthLogin_Output;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC001_LoginStep extends BaseClass {

	Response response;
	public static GlobalData globalData = new GlobalData();

	@Given("User add header")
	public void userAddHeader() {
		addHeader("accept", "application/json");
	}

	@When("User add basic authentication for login")
	public void userAddBasicAuthenticationForLogin() throws FileNotFoundException, IOException {
		addBasicAuth(getPropertyFileValue("userName"), getPropertyFileValue("password"));
	}

	@When("User send {string} request for login endpoint")
	public void userSendRequestForLoginEndpoint(String type) {
		response = addRequest(type, Endpoints.POSTMANBASICAUTHLOGIN);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		    System.out.println(resBodyAsPrettyString);
		int actStatusCode = getStatusCode(response);
		globalData.setStatusCode(actStatusCode);

	}

	@Then("User should verify the login response body firstName present as {string} and get the logtoken saved")
	public void userShouldVerifyTheLoginResponseBodyFirstNamePresentAsAndGetTheLogtokenSaved(String expFirstName) {
		
		BasicAuthLogin_Output postmanBasicAuthLogin_Output_Pojo = response.as(BasicAuthLogin_Output.class);

		String actFirstName = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		Assert.assertEquals("Verify Firstname for login Endpoint", expFirstName, actFirstName);
		String logToken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		globalData.setLogtoken(logToken);
	}
}

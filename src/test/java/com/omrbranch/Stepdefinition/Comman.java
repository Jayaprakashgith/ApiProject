package com.omrbranch.Stepdefinition;

import org.junit.Assert;
import io.cucumber.java.en.Then;

public class Comman {

	@Then("User should verify the status code is {int}")
	public void userShouldVerifyTheStatusCodeIs(int expStatusCode) {

		int actStatusCode = TC001_LoginStep.globalData.getStatusCode();
			System.out.println(actStatusCode);
			Assert.assertEquals("Verify status Code", expStatusCode, actStatusCode);

		}

	}



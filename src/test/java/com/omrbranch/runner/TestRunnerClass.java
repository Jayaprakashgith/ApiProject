package com.omrbranch.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.reports.Reporting;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(tags = "@Address",features = "src\\test\\resources\\Features",glue = "com.omrbranch.Stepdefinition",dryRun =false ,publish = true ,monochrome = true ,plugin = {"pretty","json:target/output.json","html:target/output.html"})
public class TestRunnerClass extends BaseClass {
	
	@AfterClass
	public static void afterclass() {
		Reporting.generateJVMReporting(getProjectPath()+"\\target\\output.json");
	}
}
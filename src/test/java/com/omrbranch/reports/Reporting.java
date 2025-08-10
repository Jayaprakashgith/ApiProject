package com.omrbranch.reports;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting extends BaseClass {
	public static void generateJVMReporting(String jsonFile) {
		
		
		
		File file=new File(getProjectPath()+"\\target");
		
		Configuration configuration =new Configuration(file, "OmrEcommerce");

		configuration.addClassifications("OS", "Windows11");
		configuration.addClassifications("Browser","Chrome");
		configuration.addClassifications("BrowserVersion", "132");
		configuration.addClassifications("Sprint", "14");
		configuration.addClassifications("Testing", "Regression");
		
		List<String> jsonFiles= new ArrayList<String>();
		jsonFiles.add(jsonFile);
		
		ReportBuilder builder=new ReportBuilder(jsonFiles, configuration);
		
		builder.generateReports();
		
		}

}

package org.test;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.report.Report;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\workspace\\20-June\\Project_1\\src\\test\\resources\\Feature\\HomePage.feature",
glue="org.step",
plugin="html:C:\\workspace\\20-June\\Project_1\\target\\ReportFiles\\Reportfile_store.html")

public class TestRunner{
	
	@AfterClass
	public static void report() {
		Report.generatereport("C:\\workspace\\20-June\\Project_1\\target\\ReportFiles\\Reportfile_store.html");
	}
}

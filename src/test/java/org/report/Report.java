package org.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;


public class Report {
	

	public static void generatereport(String reportfile) {
		File f=new File("C:\\workspace\\20-June\\Project_1\\target\\ReportFiles");
		Configuration configuration=new Configuration(f,"Automation_WebSite");
		configuration.addClassifications("Browser","Chrome");
		configuration.addClassifications("Version","7.15.0");
		configuration.addClassifications("Java-JDK version","JDK-11");
		configuration.addClassifications("OS","Windows");
		
		List<String> li=new ArrayList<String>();
		li.add(reportfile);
		
		ReportBuilder reportbuilder=new ReportBuilder(li,configuration);
		reportbuilder.generateReports();
		
		
		
		
		
	}

}

package com.abc.www;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/login.feature",
		glue= "com.abc.www",
		plugin = {"pretty",
		"junit:target/JUnitReports/report.xml",
		"json:target/JSONReports/report.json",
		"html:target/HTMLReports/report.html"}
	)
public class RunnerLogin {}

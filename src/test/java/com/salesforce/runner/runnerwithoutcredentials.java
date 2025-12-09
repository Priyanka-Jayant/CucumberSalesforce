package com.salesforce.runner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;

import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//features= {"C:\\EclipseWorkspace\\Cucumbersalesforce\\Features\\LoginwithoutCredentials.feature"},
		features= {"C:\\EclipseWorkspace\\Cucumbersalesforce\\Features"},
		glue= {"com.salesforce.steps"},
		plugin= {"pretty","html:target/cucumber-reports/cucumber.html",
				          "json:target/cucumber-reports/cucumber.json"}
		)

public class runnerwithoutcredentials {

}

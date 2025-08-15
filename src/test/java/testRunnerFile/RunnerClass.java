package testRunnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/Folder/LoginTesting.feature",
	    glue = {"stepDef"},
	    
	    tags = "@SmokeTest",  //  Runs only SmokeTest-tagged scenarios
	    monochrome = true,
	    dryRun = false,
	    plugin = {
	        "pretty",
	        "html:target/HtmlReports",
	        "json:target/cucumber.json",
	        "junit:target/cucumber.xml"
	    }
	    )

public class RunnerClass extends AbstractTestNGCucumberTests{

}

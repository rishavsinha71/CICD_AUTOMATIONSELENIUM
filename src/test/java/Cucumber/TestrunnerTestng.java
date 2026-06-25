package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features="src/test/java/Cucumber",
	    glue="Stepdefination",
	    monochrome=true,
	    plugin={"html:target/cucumber.html"}
	)
public class TestrunnerTestng extends AbstractTestNGCucumberTests {

}
//features="G:\\Seleniumframworkdesign\\src\\test\\java\\Cucumber\\purchasestandaslonetest2.feature",
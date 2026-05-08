package com.qa.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(plugin={"pretty","summary","html:target/cucumber/cucumber.html"},
        dryRun = false,
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        features = "src/test/resources",
        glue = "/com/qa/stepdef",
        tags = "@test"
        )
public class MyPixel5API30RunnerTest extends RunnerBase {



}

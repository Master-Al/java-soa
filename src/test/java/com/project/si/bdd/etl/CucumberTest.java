package com.project.si.bdd.etl;

import io.quarkiverse.cucumber.CucumberOptions;
import io.quarkiverse.cucumber.CucumberQuarkusTest;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.project.si.bdd.etl",
    plugin = "summary"
)
public class CucumberTest extends CucumberQuarkusTest {
}

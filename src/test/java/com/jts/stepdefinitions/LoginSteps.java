package com.jts.stepdefinitions;

import io.cucumber.java.en.*;

public class LoginSteps {
    @Given("the user is on the login page")
    public void navigateToLogin() {
        System.out.println("Navigating to login page...");
        // Integration code (e.g., Selenium's driver.get()) goes here
    }

    @When("the user enters valid credentials")
    public void enterCredentials() {
        System.out.println("Entering username and password...");
    }

    @Then("the user should be redirected to the dashboard")
    public void verifyDashboard() {
        System.out.println("Verifying dashboard redirection...");
    }
}

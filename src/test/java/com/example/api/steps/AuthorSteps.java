package com.example.api.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

public class AuthorSteps {

    private Response response;

    @Given("I send a GET request to {string}")
    public void i_send_a_get_request_to(String url) {
        response = given()
                .when()
                .get(url)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    @Then("the response should contain {string} as {string}")
    public void the_response_should_contain_as(String key, String expectedValue) {
        String actualValue = response.jsonPath().getString(key);
        assertThat("Mismatch for key: " + key, actualValue, equalTo(expectedValue));
    }

    @Then("the response should contain {string} with value {string}")
    public void the_response_should_contain_with_value(String key, String expectedValue) {
        assertThat("Expected value not found in " + key,
                response.jsonPath().getList(key),
                hasItem(expectedValue));
    }
}
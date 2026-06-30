package stepdefinitions;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class APISteps {
	
	private Response response;
	
	@Given("User sends GET request")
    public void user_sends_get_request() {
		response = given()

	            .when()
	            .get("https://echo.free.beeceptor.com/sample-request?author=beeceptor");
    }

    @Then("User validates GET response")
    public void user_validates_get_response() {
    	response.prettyPrint();
    	
    	Assert.assertEquals(response.getStatusCode(), 200); //Status Code Verification
    	Assert.assertEquals(response.jsonPath().getString("path"), "/sample-request?author=beeceptor");
    	Assert.assertNotNull(response.jsonPath().getString("ip"));
    	
    	//Headers
    	
    	Assert.assertEquals(response.jsonPath().getString("headers.Host"), "echo.free.beeceptor.com");
    	Assert.assertTrue(response.jsonPath().getString("headers.User-Agent").contains("Apache-HttpClient"));
    	Assert.assertEquals(response.jsonPath().getString("headers.Accept"), "*/*");
    	Assert.assertEquals(response.jsonPath().getString("parsedQueryParams.author"),
                "beeceptor");

    }

    @Given("User sends POST request")
    public void user_sends_post_request() {
    	String payload = "{\r\n"
    			+ "  \"order_id\": \"12345\",\r\n"
    			+ "  \"customer\": {\r\n"
    			+ "    \"name\": \"Jane Smith\",\r\n"
    			+ "    \"email\": \"janesmith@example.com\",\r\n"
    			+ "    \"phone\": \"1-987-654-3210\",\r\n"
    			+ "    \"address\": {\r\n"
    			+ "      \"street\": \"456 Oak Street\",\r\n"
    			+ "      \"city\": \"Metropolis\",\r\n"
    			+ "      \"state\": \"NY\",\r\n"
    			+ "      \"zipcode\": \"10001\",\r\n"
    			+ "      \"country\": \"USA\"\r\n"
    			+ "    }\r\n"
    			+ "  },\r\n"
    			+ "  \"items\": [\r\n"
    			+ "    {\r\n"
    			+ "      \"product_id\": \"A101\",\r\n"
    			+ "      \"name\": \"Wireless Headphones\",\r\n"
    			+ "      \"quantity\": 1,\r\n"
    			+ "      \"price\": 79.99\r\n"
    			+ "    },\r\n"
    			+ "    {\r\n"
    			+ "      \"product_id\": \"B202\",\r\n"
    			+ "      \"name\": \"Smartphone Case\",\r\n"
    			+ "      \"quantity\": 2,\r\n"
    			+ "      \"price\": 15.99\r\n"
    			+ "    }\r\n"
    			+ "  ],\r\n"
    			+ "  \"payment\": {\r\n"
    			+ "    \"method\": \"credit_card\",\r\n"
    			+ "    \"transaction_id\": \"txn_67890\",\r\n"
    			+ "    \"amount\": 111.97,\r\n"
    			+ "    \"currency\": \"USD\"\r\n"
    			+ "  },\r\n"
    			+ "  \"shipping\": {\r\n"
    			+ "    \"method\": \"standard\",\r\n"
    			+ "    \"cost\": 5.99,\r\n"
    			+ "    \"estimated_delivery\": \"2024-11-15\"\r\n"
    			+ "  },\r\n"
    			+ "  \"order_status\": \"processing\",\r\n"
    			+ "  \"created_at\": \"2024-11-07T12:00:00Z\"\r\n"
    			+ "}\r\n"
    			+ "";
    	
    	response = given()
    	        .contentType(ContentType.JSON)
    	        .body(payload)

    	.when()
    	        .post("https://echo.free.beeceptor.com/sample-request?author=beeceptor");

    }

    @Then("User validates POST response")
    public void user_validates_post_response() {
    	response.prettyPrint();
    	    // Status Code
    	    Assert.assertEquals(response.getStatusCode(), 200);

    	    // Customer Information
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.customer.name"), "Jane Smith");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.customer.email"), "janesmith@example.com");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.customer.phone"), "1-987-654-3210");

    	    // Address
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.customer.address.city"), "Metropolis");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.customer.address.country"), "USA");

    	    // Product Information
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.items[0].product_id"), "A101");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.items[0].name"), "Wireless Headphones");

    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.items[1].product_id"), "B202");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.items[1].name"), "Smartphone Case");

    	    // Payment Details
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.payment.method"), "credit_card");
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.payment.transaction_id"), "txn_67890");
    	    Assert.assertEquals(response.jsonPath().getFloat("parsedBody.payment.amount"), 111.97f);
    	    Assert.assertEquals(response.jsonPath().getString("parsedBody.payment.currency"), "USD");
    	}

    }



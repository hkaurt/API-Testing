package apitests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.clients.ProductAPIClient;
import api.models.product.AddNewProduct;
import io.restassured.response.Response;

public class ProductTests {

	@Test
	public void testCreateProduct() {
	// use the ProductRequest model to send structured data
	AddNewProduct productRequest = new AddNewProduct(213, "Watermelon seedless", 29.00, "Sweet seedless Watermelon","Produce");

	// Create the product and get the response
	Response response = ProductAPIClient.addNewProduct(productRequest);

	//Validate response status code and body (example)
	Assert.assertEquals(response.getStatusCode() , 201 , "Expected status code 201");
	System.out.println("Category: " + response.jsonPath().getString("category"));
	Assert.assertEquals(response.jsonPath().getString("category"), "Produce");
	
}
}

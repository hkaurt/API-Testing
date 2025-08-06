package api.clients;

import api.models.product.AddNewProduct;
import io.restassured.response.Response;

public class ProductAPIClient extends BaseAPIClient {

	private static final String PRODUCTS_ENDPOINT ="/products";
	
	//get product by ID, returns Response Object
	public static Response getSingleProduct(String productId) {
		
		String endpoint= PRODUCTS_ENDPOINT + "/" + productId;
		return sendGetRequest(endpoint);
		
	}
	
	//Add product, returns Response object
	public static Response addNewProduct(AddNewProduct productRequest) {
		return sendPostRequest(PRODUCTS_ENDPOINT, productRequest);
	}
	
	
	
}

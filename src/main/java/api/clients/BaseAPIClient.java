package api.clients;

import api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseAPIClient {

	protected static String baseUri = ConfigManager.getConfigValue("base.url");

	protected static RequestSpecification requestSpec;

	static {

		RestAssured.baseURI = baseUri;
		requestSpec = RestAssured.given().header("Content-Type", "application/json");

	}

	public static Response sendGetRequest(String endpoint) {
		return RestAssured.given().spec(requestSpec).when().get(endpoint).then().extract().response();

	}

	public static Response sendPostRequest(String endpoint, Object requestBody) {

		return RestAssured.given().spec(requestSpec).body(requestBody).when().post(endpoint).then().extract()
				.response();

	}

	public static Response sendPutRequest(String endpoint, Object requestBody) {

		return RestAssured.given().spec(requestSpec).body(requestBody).when().put(endpoint).then().extract().response();

	}

	public static Response sendDeleteRequest(String endpoint, Object requestBody) {

		return RestAssured.given().spec(requestSpec).when().delete(endpoint).then().extract().response();

	}

	public static Response sendPatchRequest(String endpoint, Object requestBody) {

		return RestAssured.given().spec(requestSpec).body(requestBody).when().patch(endpoint).then().extract()
				.response();

	}

}

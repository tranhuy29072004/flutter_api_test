//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ProductApiTest {
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://api.escuelajs.co";
    }

    @Test
    public void testGetProductsStatusCode() {
        ((ValidatableResponse)((Response)RestAssured.given().when().get("/api/v1/products", new Object[0])).then()).statusCode(200);
    }

    @Test
    public void testGetProductsStructure() {
        ((ValidatableResponse)((ValidatableResponse)((ValidatableResponse)((ValidatableResponse)((ValidatableResponse)((Response)RestAssured.given().when().get("/api/v1/products", new Object[0])).then()).statusCode(200)).body("[0].id", Matchers.notNullValue(), new Object[0])).body("[0].title", Matchers.notNullValue(), new Object[0])).body("[0].price", Matchers.greaterThan(0), new Object[0])).body("[0].category", Matchers.notNullValue(), new Object[0]);
    }

    @Test
    public void testGetProductsByIdRange() {
        for(int id = 30; id <= 60; ++id) {
            System.out.println("\ud83d\udd0d Đang test sản phẩm ID: " + id);
            int statusCode = ((ValidatableResponse)((Response)RestAssured.given().when().get("/api/v1/products/" + id, new Object[0])).then()).extract().statusCode();
            if (statusCode == 200) {
                ((ValidatableResponse)((ValidatableResponse)((ValidatableResponse)((Response)RestAssured.given().when().get("/api/v1/products/" + id + "\n", new Object[0])).then()).statusCode(200)).body("id", Matchers.equalTo(id), new Object[0])).body("title", Matchers.notNullValue(), new Object[0]);
                System.out.println("✅ Tìm thấy sản phẩm ID: " + id + "\n");
            } else if (statusCode == 400) {
                System.out.println("❌ Không tìm thấy sản phẩm ID: " + id + "\n");
            } else {
                System.out.println("⚠️ Lỗi khác với sản phẩm ID: " + id + " - Mã lỗi: " + statusCode + "\n");
            }
        }

    }

    @Test
    public void testGetProductsByCategory() {
        ((ValidatableResponse)((ValidatableResponse)((Response)RestAssured.given().queryParam("categoryId", new Object[]{1}).when().get("/api/v1/products", new Object[0])).then()).statusCode(200)).body("category.id", Matchers.everyItem(Matchers.equalTo(1)), new Object[0]);
    }

    @Test
    public void testResponseTime() {
        ((ValidatableResponse)((ValidatableResponse)((Response)RestAssured.given().when().get("/api/v1/products", new Object[0])).then()).statusCode(200)).time(Matchers.lessThan(2000L));
    }

    @Test
    public void testAddUpdateDeleteProduct() {
        int productId = addProduct();
        updateProduct(productId);
        deleteProduct(productId);
    }

    public int addProduct() {
        String newProductJson = "{\n" +
                "    \"categoryId\": 3,\n" +
                "    \"title\": \"Sản phẩm test API\",\n" +
                "    \"price\": 999,\n" +
                "    \"description\": \"Mô tả sản phẩm test\",\n" +
                "    \"images\": [\n" +
                "        \"https://i.imgur.com/qNOjJje.jpeg\",\n" +
                "        \"https://i.imgur.com/abcd123.jpeg\"\n" +
                "    ]\n" +
                "}";

        Response addResponse = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(newProductJson)
                .when()
                .post("/api/v1/products/");

        if (addResponse.statusCode() != 200 && addResponse.statusCode() != 201) {
            throw new RuntimeException("❌ Lỗi thêm sản phẩm: " + addResponse.asString());
        }

        int newProductId = addResponse.jsonPath().getInt("id");
        System.out.println("✅ Thêm sản phẩm thành công với ID: " + newProductId);
        return newProductId;
    }

    public void updateProduct(int productId) {
        String updatedProductJson = "{\n" +
                "    \"title\": \"Sản phẩm API đã sửa\",\n" +
                "    \"price\": 888,\n" +
                "    \"description\": \"Mô tả đã cập nhật\",\n" +
                "    \"images\": [\n" +
                "        \"https://i.pravatar.cc\"\n" +
                "    ]\n" +
                "}";

        Response updateResponse = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(updatedProductJson)
                .when()
                .put("/api/v1/products/" + productId);

        if (updateResponse.statusCode() != 200) {
            throw new RuntimeException("❌ Lỗi sửa sản phẩm: " + updateResponse.asString());
        }

        System.out.println("✅ Sửa sản phẩm thành công với ID: " + productId);
    }

    public void deleteProduct(int productId) {
        Response deleteResponse = RestAssured.given()
                .when()
                .delete("/api/v1/products/" + productId);

        if (deleteResponse.statusCode() != 200 && deleteResponse.statusCode() != 204) {
            throw new RuntimeException("❌ Lỗi xóa sản phẩm: " + deleteResponse.asString());
        }

        System.out.println("✅ Xóa sản phẩm thành công với ID: " + productId);

        RestAssured.given()
                .when()
                .get("/api/v1/products/" + productId)
                .then()
                .statusCode(400);

        System.out.println("🗑️ Đã xác nhận sản phẩm bị xóa.");
    }

}

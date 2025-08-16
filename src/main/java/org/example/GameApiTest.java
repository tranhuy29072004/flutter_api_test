package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static io.restassured.RestAssured.given;

public class GameApiTest {
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://www.mmobomb.com/api1";
    }

    @Test
    public void TestAllGames(){
        given()
                .when()
                .get("/games")
                .then()
                .statusCode(200);
    }

    @Test
    public void TestGamesByPlatform(){
        String[]  platforms = {"pc","browser"};
        for( String  platform : platforms ){
            Response res = RestAssured
                    .given()
                    .when()
                    .get("games?platform=" + platform);
            res.then().statusCode(200);
            System.out.println("Platform: " + platform);
            System.out.println("Status Code: " + res.statusCode() + "\n");
        }
    }

    @Test
    public void TestGameByCategory(){
        String[] categories = {"mmorpg", "shooter", "strategy", "moba", "racing",
                "sports", "social", "sandbox", "open-world", "survival", "pvp", "pve",
                "pixel", "voxel", "zombie", "turn-based", "first-person", "third-Person",
                "top-down", "tank", "space", "sailing", "side-scroller", "superhero",
                "permadeath", "card", "battle-royale", "mmofps", "mmotps", "3d", "2d",
                "anime", "fantasy", "sci-fi", "fighting", "action-rpg", "action", "military",
                "martial-arts", "flight", "low-spec", "tower-defense", "horror", "mmorts"};
        for( String  category : categories ){
            Response res = RestAssured
                    .given()
                    .when()
                    .get("games?category=" + category);
            res.then().statusCode(200);
            System.out.println("Category: " + category);
            System.out.println("Status Code: " + res.statusCode() + "\n");
        }
    }

    @Test
    public void TestSortAllGame(){
        String[] sorts = {"release-date", "popularity", "alphabetical", "relevance"};
        for( String  sort : sorts ){
            Response res = RestAssured
                    .given()
                    .when()
                    .get("games?sort-by=" + sort);
            res.then().statusCode(200);
            System.out.println("Sort by: " + sort);
            System.out.println("Status Code: " + res.statusCode() + "\n");
        }
    }

    @Test
    public void TestGameDetail(){
        int randomID = ThreadLocalRandom.current().nextInt(2, 1148);
        System.out.println("Test detail gameID: " + randomID);
        Response res = RestAssured
                .given()
                .when()
                .get("game?id" + randomID);
        res.then().statusCode(200);
        System.out.println("GameID: " + randomID);
        System.out.println("Status Code: " + res.statusCode() + "\n");

    }
}

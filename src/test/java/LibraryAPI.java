
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class LibraryAPI {

    //Using HashMap
    @Test
    public void addBook2() throws IOException {
        DataDriven d=new DataDriven();
        ArrayList data=d.getData("RestAddBook","RestAssured");
        HashMap<String,Object> map=  new HashMap<>();
        map.put("name",data.get(1));
        map.put("isbn",data.get(2));
        map.put("aisle",data.get(3));
        map.put("author",data.get(4));
        RestAssured.baseURI="http://216.10.245.166";
        String response=given().header("Content-Type","application/json")
                .body(map).log().all()
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath js= new JsonPath(response);
        String ID=js.get("ID");
        System.out.println(ID);
    }


}

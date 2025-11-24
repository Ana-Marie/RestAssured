import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import io.restassured.RestAssured;
import petobjects.Category;
import petobjects.Pet;
import petobjects.Tag;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class swagerPetStoreTest {
	private Pet pet;
	
	@BeforeClass
	public static void setup() {
		RestAssured.baseURI = "https://petstore.swagger.io/v2";
		
	}
	@Before
	public void createPetObject() {
		Category category = new Category(1,"Vira-Lata");
		Tag  tag1 =  new Tag (1,"friendly");
		Tag  tag2 = new Tag (2,"trained");
		List<Tag> tags = new ArrayList<Tag>();
		tags.add(tag1);
		tags.add(tag2);
		List<String> photoURLs = new ArrayList<>();
		photoURLs.add("https://example.com/photo1.jpg");
		photoURLs.add("https://example.com/photo2.jpg");
		this.pet = new Pet(123456,category,"Caramelo", photoURLs,tags,"available");
	}

	@Test
	    public void CP001_addNewPet() {
		
		
	        given()
	            .log().all()
	            .contentType("application/json")
	            .body(pet)
	        .when()
	            .post("/pet")
	        .then()
	            .log().all()
	            .statusCode(200)
	            .body("id", is(123456))
	            .body("name", equalTo("Caramelo"));
	         
	    }
	@Test
	public void CP002_getPetById() {
		
		given().contentType("application/json").pathParam("petId", 123456).when().get("/pet/{petId}").then()
				.statusCode(200)
				.body("name", equalTo("Caramelo"))
				.body("category.id", is(1))
				.body("category.name", is("Vira-Lata")).body("photoUrls[0]", containsString("photo1"))
				.body("photoUrls[1]", containsString("photo2")).body("tags[0].id", is(1))
				.body("tags[0].name", is("friendly")).body("tags[-1].id", is(2)).body("tags[-1].name", is("trained"))
				.body("status", equalTo("available"));

	}

	@Test
	public void CP003_updatePetStatusByPut() {
		pet.setStatus("pending");
		given().contentType("application/json")
				.body(pet)
				.when()
					.put("/pet")
				.then()
					.statusCode(200)
					.body("status", is("pending"));
		

	}

	@Test
	public void CP004_updatePetStatusByPost() {
		
		given()
			.log().all()
			.contentType("application/x-www-form-urlencoded")
			.pathParam("petId", 123456L)
			.formParam("status", "sold")
		.when()
		.post("/pet/{petId}")
		.then()
		.log().all()
			.statusCode(200)
			.body("code", is(200))
			.body("message",is("123456"));

	}
	@Test
	public void CP005_getPetByStatus() {
		List<Long> idsList=
		given().contentType("application/json")
		.queryParam("status", "sold")
		.when()
			.get("/pet/findByStatus")
		.then()
			.log().all()
				.statusCode(200)
				.extract().jsonPath().getList("id", Long.class);
		Assert.assertTrue(idsList.contains(123456L));

	}

	@Test
	public void CP006_deletePet() {
		given().contentType("application/json").pathParam("petId", "123456").when().delete("/pet/{petId}").then()
				.statusCode(200).body("message", is("123456"));

	}

}

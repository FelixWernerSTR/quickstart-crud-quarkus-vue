package de.svi.partner.web.rest;

import static io.restassured.RestAssured.given;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import static jakarta.ws.rs.core.Response.Status.METHOD_NOT_ALLOWED;
import static jakarta.ws.rs.core.Response.Status.NOT_FOUND;
import static jakarta.ws.rs.core.Response.Status.NO_CONTENT;
import static jakarta.ws.rs.core.Response.Status.OK;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.svi.partner.domain.PartnerDto;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;

@QuarkusTest
class PartnerResourceTest {
  
  private static final TypeRef<PartnerDto> ENTITY_TYPE = new TypeRef<>() {
  };
  
  private static final TypeRef<List<PartnerDto>> LIST_OF_ENTITY_TYPE = new TypeRef<>() {
  };
  
  private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
  private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";
  
  private static final String DEFAULT_NAME = "AAAAAAAAAA";
  private static final String UPDATED_NAME = "BBBBBBBBBB";
  
  private static final String DEFAULT_VORNAME = "AAAAAAAAAA";
  private static final String UPDATED_VORNAME = "BBBBBBBBBB";
  
  private static final Date DEFAULT_GEBURTS_DATUM = new Date();
  private static final Date UPDATED_GEBURTS_DATUM = new Date();
  
  private static final String DEFAULT_STRASSE = "AAAAAAAAAA";
  private static final String UPDATED_STRASSE = "BBBBBBBBBB";
  
  private static final Integer DEFAULT_HAUS_NUMMER = 0;
  private static final Integer UPDATED_HAUS_NUMMER = 1;
  
  private static final Integer DEFAULT_PLZ = 0;
  private static final Integer UPDATED_PLZ = 1;
  
  private static final String DEFAULT_LAND = "AAAAAAAAAA";
  private static final String UPDATED_LAND = "BBBBBBBBBB";
  
  String adminToken = UUID.randomUUID().toString();
  
  PartnerDto partner;
  
  /**
   * Create an entity for this test.
   * <p>
   * This is a static method, as tests for other entities might also need it,
   * if they test an entity which requires the current entity.
   */
  public static PartnerDto createEntity() {
    var partner = new PartnerDto();
    partner.description = DEFAULT_DESCRIPTION;
    partner.name = DEFAULT_NAME;
    partner.vorname = DEFAULT_VORNAME;
    partner.geburtsDatum = DEFAULT_GEBURTS_DATUM;
    partner.strasse = DEFAULT_STRASSE;
    partner.hausNummer = DEFAULT_HAUS_NUMMER;
    partner.plz = DEFAULT_PLZ;
    partner.land = DEFAULT_LAND;
    return partner;
  }
  
  @BeforeEach
  void initTest() {
    partner = createEntity();
  }
  
  @Test
  void createPartner() {
    var databaseSizeBeforeCreate = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE)
        .size();
    
    // Create the Partner
    partner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .extract()
        .as(ENTITY_TYPE);
    
    // Validate the Partner in the database
    var partnerList = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE);
    
    assertThat(partnerList).hasSize(databaseSizeBeforeCreate + 1);
    var testPartner = partnerList.stream().filter(it -> partner.id.equals(it.id)).findFirst().get();
    assertThat(testPartner.description).isEqualTo(DEFAULT_DESCRIPTION);
    assertThat(testPartner.name).isEqualTo(DEFAULT_NAME);
    assertThat(testPartner.vorname).isEqualTo(DEFAULT_VORNAME);
    assertThat(testPartner.geburtsDatum).isEqualTo(DEFAULT_GEBURTS_DATUM);
    assertThat(testPartner.strasse).isEqualTo(DEFAULT_STRASSE);
    assertThat(testPartner.hausNummer).isEqualTo(DEFAULT_HAUS_NUMMER);
    assertThat(testPartner.plz).isEqualTo(DEFAULT_PLZ);
    assertThat(testPartner.land).isEqualTo(DEFAULT_LAND);
  }
  
  @Test
  void createPartnerWithExistingId() {
    var databaseSizeBeforeCreate = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE)
        .size();
    
    // Create the Partner with an existing ID
    partner.id = 1L;
    
    // An entity with an existing ID cannot be created, so this API call must fail
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(NOT_FOUND.getStatusCode());
    
    // Validate the Partner in the database
    var partnerList = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE);
    
    assertThat(partnerList).hasSize(databaseSizeBeforeCreate);
  }
  
  @Test
  void updatePartner() {
    // Initialize the database
    partner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .extract()
        .as(ENTITY_TYPE);
    
    var databaseSizeBeforeUpdate = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE)
        .size();
    
    // Get the partner
    var updatedPartner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners/{id}", partner.id)
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .body()
        .as(ENTITY_TYPE);
    
    // Update the partner
    updatedPartner.description = UPDATED_DESCRIPTION;
    updatedPartner.name = UPDATED_NAME;
    updatedPartner.vorname = UPDATED_VORNAME;
    updatedPartner.geburtsDatum = UPDATED_GEBURTS_DATUM;
    updatedPartner.strasse = UPDATED_STRASSE;
    updatedPartner.hausNummer = UPDATED_HAUS_NUMMER;
    updatedPartner.plz = UPDATED_PLZ;
    updatedPartner.land = UPDATED_LAND;
    
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(updatedPartner)
        .when()
        .put("/api/partners/" + partner.id)
        .then()
        .statusCode(OK.getStatusCode());
    
    // Validate the Partner in the database
    var partnerList = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE);
    
    assertThat(partnerList).hasSize(databaseSizeBeforeUpdate);
    var testPartner = partnerList.stream().filter(it -> updatedPartner.id.equals(it.id)).findFirst().get();
    assertThat(testPartner.description).isEqualTo(UPDATED_DESCRIPTION);
    assertThat(testPartner.name).isEqualTo(UPDATED_NAME);
    assertThat(testPartner.vorname).isEqualTo(UPDATED_VORNAME);
    assertThat(testPartner.geburtsDatum).isEqualTo(UPDATED_GEBURTS_DATUM);
    assertThat(testPartner.strasse).isEqualTo(UPDATED_STRASSE);
    assertThat(testPartner.hausNummer).isEqualTo(UPDATED_HAUS_NUMMER);
    assertThat(testPartner.plz).isEqualTo(UPDATED_PLZ);
    assertThat(testPartner.land).isEqualTo(UPDATED_LAND);
  }
  
  @Test
  void updateNonExistingPartner() {
    var databaseSizeBeforeUpdate = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE)
        .size();
    
    // If the entity doesn't have an ID, it will throw BadRequestAlertException
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .put("/api/partners/" + Long.MAX_VALUE)
        .then()
        .statusCode(METHOD_NOT_ALLOWED.getStatusCode());
    
    // Validate the Partner in the database
    var partnerList = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE);
    
    assertThat(partnerList).hasSize(databaseSizeBeforeUpdate);
  }
  
  @Test
  void deletePartner() {
    // Initialize the database
    partner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .extract()
        .as(ENTITY_TYPE);
    
    var databaseSizeBeforeDelete = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE)
        .size();
    
    // Delete the partner
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .delete("/api/partners/{id}", partner.id)
        .then()
        .statusCode(NO_CONTENT.getStatusCode());
    
    // Validate the database contains one less item
    var partnerList = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(LIST_OF_ENTITY_TYPE);
    
    assertThat(partnerList).hasSize(databaseSizeBeforeDelete - 1);
  }
  
  @Test
  void getAllPartners() {
    // Initialize the database
    partner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .extract()
        .as(ENTITY_TYPE);
    
    // Get all the partnerList
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners?sort=id,desc")
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .body("id", hasItem(partner.id.intValue()))
        .body("description", hasItem(DEFAULT_DESCRIPTION.toString()))
        .body("name", hasItem(DEFAULT_NAME))
        .body("vorname", hasItem(DEFAULT_VORNAME))
        //.body("geburtsDatum", hasItem(TestUtil.formatDateTime(DEFAULT_GEBURTS_DATUM)))
        .body("strasse", hasItem(DEFAULT_STRASSE))
        .body("hausNummer", hasItem(DEFAULT_HAUS_NUMMER.intValue()))
        .body("plz", hasItem(DEFAULT_PLZ.intValue()))
        .body("land", hasItem(DEFAULT_LAND));
  }
  
  @Test
  void getPartner() {
    // Initialize the database
    partner = given().auth()
        .preemptive()
        .oauth2(adminToken)
        .contentType(APPLICATION_JSON)
        .accept(APPLICATION_JSON)
        .body(partner)
        .when()
        .post("/api/partners")
        .then()
        .statusCode(OK.getStatusCode())
        .extract()
        .as(ENTITY_TYPE);
    
    var response = given() // Get the partner
        .auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners/{id}", partner.id)
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .extract()
        .as(ENTITY_TYPE);
    
    // Get the partner
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners/{id}", partner.id)
        .then()
        .statusCode(OK.getStatusCode())
        .contentType(APPLICATION_JSON)
        .body("id", is(partner.id.intValue()))
        .body("description", is(DEFAULT_DESCRIPTION.toString()))
        .body("name", is(DEFAULT_NAME))
        .body("vorname", is(DEFAULT_VORNAME))
        //.body("geburtsDatum", is(TestUtil.formatDateTime(DEFAULT_GEBURTS_DATUM)))
        .body("strasse", is(DEFAULT_STRASSE))
        .body("hausNummer", is(DEFAULT_HAUS_NUMMER.intValue()))
        .body("plz", is(DEFAULT_PLZ.intValue()))
        .body("land", is(DEFAULT_LAND));
  }
  
  @Test
  void getNonExistingPartner() {
    // Get the partner
    given().auth()
        .preemptive()
        .oauth2(adminToken)
        .accept(APPLICATION_JSON)
        .when()
        .get("/api/partners/{id}", Long.MAX_VALUE)
        .then()
        .statusCode(OK.getStatusCode());//to check
  }
}

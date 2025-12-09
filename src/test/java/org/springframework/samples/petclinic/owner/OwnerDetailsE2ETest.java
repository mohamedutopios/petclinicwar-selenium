package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OwnerDetailsE2ETest {

    private static WebDriver driver;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeAll
    static void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    @Order(1)
    void testOwnerDetailsPageContent() {

        // Owner 1 existe dans les données PetClinic
        driver.get(BASE_URL + "/owners/1");

        // Titre principal
        WebElement title = driver.findElement(By.tagName("h2"));
        assertEquals("Owner Information", title.getText());

        // Vérification du nom
        WebElement nameValue = driver.findElement(By.xpath("//td/b"));
        assertTrue(nameValue.getText().contains("George Franklin"));

        // Adresse
        WebElement address = driver.findElement(By.xpath("//tr[td[text()='Address']]/td[2]"));
        assertEquals("110 W. Liberty St.", address.getText());

        // Ville
        WebElement city = driver.findElement(By.xpath("//tr[td[text()='City']]/td[2]"));
        assertEquals("Madison", city.getText());

        // Téléphone
        WebElement tel = driver.findElement(By.xpath("//tr[td[text()='Telephone']]/td[2]"));
        assertEquals("6085551023", tel.getText());
    }

    @Test
    @Order(2)
    void testEditOwnerButton() {
        driver.get(BASE_URL + "/owners/1");

        WebElement editBtn = driver.findElement(By.linkText("Edit Owner"));
        assertNotNull(editBtn);

        editBtn.click();

        assertTrue(driver.getCurrentUrl().contains("/owners/1/edit"));
        assertTrue(driver.findElement(By.tagName("h2")).getText().contains("Owner"));
    }

    @Test
    @Order(3)
    void testPetListDisplayed() {
        driver.get(BASE_URL + "/owners/1");

        List<WebElement> petNames = driver.findElements(By.xpath("//dl/dt[.='Name']/following-sibling::dd[1]"));
        assertFalse(petNames.isEmpty(), "Il doit y avoir au moins un pet");

        // Exemple : vérifier le premier pet
        String firstPetName = petNames.get(0).getText();
        assertEquals("Leo", firstPetName);
    }

    @Test
    @Order(4)
    void testVisitsDisplayed() {
        driver.get(BASE_URL + "/owners/1");

        // On récupère les lignes de visits
        List<WebElement> visitRows = driver.findElements(By.xpath("//table[@class='table-condensed']/tr[td]"));
        assertFalse(visitRows.isEmpty(), "Les visites doivent s'afficher");

        // Vérifie par exemple la première description
        WebElement firstVisitDescription = visitRows.get(0).findElements(By.tagName("td")).get(1);
        assertNotNull(firstVisitDescription.getText());
    }

    @Test
    @Order(5)
    void testAddNewPetButton() {
        driver.get(BASE_URL + "/owners/1");

        WebElement addPetButton = driver.findElement(By.linkText("Add New Pet"));
        assertNotNull(addPetButton);

        addPetButton.click();

        assertTrue(driver.getCurrentUrl().contains("/owners/1/pets/new"));
    }

    @Test
    @Order(6)
    void testEditPetButton() {
        driver.get(BASE_URL + "/owners/1");

        WebElement editPetLink = driver.findElement(By.linkText("Edit Pet"));
        assertNotNull(editPetLink);

        editPetLink.click();

        assertTrue(driver.getCurrentUrl().contains("/pets"));
        assertTrue(driver.getCurrentUrl().contains("/edit"));
    }

    @Test
    @Order(7)
    void testAddVisitButton() {
        driver.get(BASE_URL + "/owners/1");

        WebElement addVisitLink = driver.findElement(By.linkText("Add Visit"));
        assertNotNull(addVisitLink);

        addVisitLink.click();

        assertTrue(driver.findElement(By.tagName("h2")).getText().contains("New Visit"));
    }
}


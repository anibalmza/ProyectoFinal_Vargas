package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class PIMPage extends BasePage {

    // Localizadores
    // ============================================================
    private By employeenameField = By.cssSelector(".oxd-autocomplete-text-input input");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By noRecordsFound = By.xpath("//span[text()='No Records Found']");
//    private By tabla = By.className("oxd-table-row");

    // Constructor
    // ============================================================
    public PIMPage(WebDriver driver) {
        super(driver);
    }

    // Verifica si estamos en la pagina de PIM
    public boolean isOnPIMPage(){
        return waitForUrlContains("pim");
    }


    // Ingresa el nombre del empleado a buscar
    public PIMPage EmployeenameField(String employeename){
        wait.until(ExpectedConditions.visibilityOfElementLocated(employeenameField));
        type(employeenameField,employeename);
        return this;
    }

    // Hace click en Search
    public void clickSearchButton() {
        click(searchButton);
    }


    // Verifica si el mensaje No Records Found es visible
    public boolean isOnNoRecordsFound(){
        return isElementVisible(noRecordsFound);
    }
}
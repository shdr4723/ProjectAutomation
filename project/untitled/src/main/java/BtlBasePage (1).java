import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BtlBasePage extends BasePage {

    @FindBy(id = "TopQuestions")
    private WebElement searchField;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement searchButton;

    public BtlBasePage(WebDriver driver){
        super(driver);
    }

    public void selectMenuOption(String mainMenuText, String subMenuText) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'" + mainMenuText + "')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'" + subMenuText + "')]"))).click();
    }

    public void search(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchField));
        searchField.clear();
        searchField.sendKeys(text);
        searchButton.click();
    }
}
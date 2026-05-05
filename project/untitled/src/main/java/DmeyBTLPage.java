import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DmeyBTLPage extends BtlBasePage {
    public DmeyBTLPage(WebDriver driver) {
        super(driver);
    }

    public void InsurancePremiumCalculator() {
        WebElement calculatorLink = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("מחשבון לחישוב דמי הביטוח")));
        calculatorLink.click();

        String expectedTitle = "חישוב דמי ביטוח עבור עצמאי, תלמיד, עולה, שוהה בחוץ לארץ ומי שלא עובד";

        // המתנה עד שהכותרת תופיע
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        String actualTitle = driver.findElement(By.tagName("h1")).getText();

        Assertions.assertEquals(expectedTitle, actualTitle, "כותרת דף המחשבון אינה תואמת!");
    }
}
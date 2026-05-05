import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.util.Random;

public class CalculateDmeyBituch extends BtlBasePage {

    public CalculateDmeyBituch(WebDriver driver) {
        super(driver);
    }

    public void fillDataForBachurYeshiva_1() {
        wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("תלמיד ישיבה"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("זכר"))).click();

        String randomDate = generateValidBirthDate();
        WebElement birthDateInput = driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date"));
        birthDateInput.sendKeys(randomDate);

        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StartNavigationTemplateContainerID_StartNextButton")).click();
    }

    public void fillDateForBachurYeshiva_2() {
        // צעד שני: מקבל קצבת נכות -> לא
        wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_GetNechut_1"))).click();

        // לחיצה על המשך
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StepNavigationTemplateContainerID_StepNextButton")).click();
    }

    public void finishCalculation() {
        // וידוא הגעה לשלב סיום (לפי הכותרת או אלמנט שמופיע בסוף)
        // הערה: יש להחליף את ה-ID ל-ID שמופיע בדף הסיום אצלך באתר
        boolean isFinish = wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "סיום"));
        Assertions.assertTrue(isFinish, "לא הגענו לדף הסיום!");

        // בדיקת התוצאות (יש להתאים את ה-ID/XPath לפי מה שמופיע בקוד ה-HTML של האתר)
        String bituahLeumi = driver.findElement(By.id("id_of_bituah_leumi")).getText(); // החליפי ב-ID הנכון
        String bituahBriut = driver.findElement(By.id("id_of_bituah_briut")).getText();
        String total = driver.findElement(By.id("id_of_total")).getText();

        Assertions.assertEquals("48", bituahLeumi, "דמי ביטוח לאומי לא תואמים!");
        Assertions.assertEquals("123.00", bituahBriut, "דמי ביטוח בריאות לא תואמים!");
        Assertions.assertEquals("171", total, "סך הכל דמי ביטוח לא תואמים!");
    }

    private String generateValidBirthDate() {
        Random rnd = new Random();
        int year = LocalDate.now().getYear() - (18 + rnd.nextInt(30));
        return "01/01/" + year;
    }
}
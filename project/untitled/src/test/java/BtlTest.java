import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BtlTest extends BaseTest{
    protected WebDriver driver;





    @Test
    public void testSearchMaternityBenefits() {
        // 1. הגדרת מחרוזת החיפוש כפי שנדרש
        String s = "חישוב סכום דמי לידה ליום";
        BtlBasePage bbp=new BtlBasePage(driver);
        bbp.search(s);
        String expectedTitle = "תוצאות חישוב עבור חישוב סכום דמי לידה ליום";
        String current = driver.findElement(By.id("lblSearchTitle")).getText();
        Assertions.assertEquals(expectedTitle, current, "הכותרת בדף התוצאות אינה תואמת לצפי!");
    }

    @Test
    public void NationalInsurancecontributions(){
        //  דמי ביטוח לאומי
        WebElement insuranceFeesLink = driver.findElement(By.linkText("דמי ביטוח"));
        insuranceFeesLink.click();
        String expectedTitle = "דמי ביטוח לאומי";
        String actualTitle = driver.findElement(By.tagName("h1")).getText();
        Assertions.assertEquals(expectedTitle, actualTitle, "הכותרת בדף דמי ביטוח אינה תואמת!");
    }

    @Test
    public void InsurancePremiumCalculator(){

    }

    @Test
    public void CalculateInsurancePremiumsForAYeshivaStudent(){

        HomePage homePage = new HomePage(driver);
        homePage.selectMenuOption("דמי ביטוח","דמי ביטוח לאומי");
        DmeyBTLPage dmeyBTLPage = new DmeyBTLPage(driver);
        dmeyBTLPage.InsurancePremiumCalculator();
        CalculateDmeyBituch calculateDmeyBituch = new CalculateDmeyBituch(driver);
        calculateDmeyBituch.fillDataForBachurYeshiva_1();
    }


    public String getLevel(){
        finde.Element(header
    }
}

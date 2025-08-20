import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PaymentWithVisa {
    WebDriver driver;


    @BeforeTest
    public void openbrowser() throws InterruptedException {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://88.80.145.121:4200/login");
        Thread.sleep(5000);
    }


    @Test(priority = 1)
    public void login() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("1");
        driver.findElement(By.id("pass")).sendKeys("123456");
        driver.findElement(By.xpath("//button[contains(text(),'تسجيل الدخول')]")).click();
        Thread.sleep(3000);

    }

    @Test(priority = 2)
    public void choosePOS() throws InterruptedException {
        Thread.sleep(5000);

        driver.findElement(By.xpath("//i[@class='fa bi bi-pencil-fill']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='UnAuthorized.']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[contains(text(),'الرئيسية')]")).click();

    }

    @Test(priority = 3)
    public void posPage() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("div[class='bg3 has-border ms-has-new-msg ms-panel ms-panel-hoverable ms-widget widgetEditing'] div[class='ms-panel-body']")).click();
        driver.findElement(By.xpath("//a[@class='d-flex'][contains(text(),'فاتورة المبيعات')]")).click();
    }

    @Test(priority = 4)
    public void selectorder() throws InterruptedException {
        Thread.sleep(3000);
        WebElement menuButton = driver.findElement(By.xpath("//span[text()='افتح القائمة']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menuButton);
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//button[contains(text(),'اختر')])[1]")).click();
        driver.findElement(By.id("coact-tab")).click();
        Thread.sleep(3000);

    }

    @Test(priority = 5)
    public void pay() throws InterruptedException {

        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[contains(@class,'btnNav') and normalize-space(text())='Visa']\n")).click();
        driver.findElement(By.xpath("//button[contains(@class,'btn-count')]\n")).click();
        driver.findElement(By.xpath("//button[contains(@class,'btn-success') and .//span[text()='إغلاق فاتورة']]\n")).click();
        Thread.sleep(4000);


    }
}





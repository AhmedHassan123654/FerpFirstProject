import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class OrderCreation {
    WebDriver driver;

    @BeforeMethod
    public void openbrowser() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://88.80.145.121:4200/login");
    }

    @Parameters("order")
    @Test
    public void fullOrderFlow(String order) throws InterruptedException {

        Thread.sleep(5000);
        login();
        choosePOS();
        posPage();
        orderrequest(Integer.parseInt(order));

        Thread.sleep(2000);


    }

    public void login() throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys("1");
        driver.findElement(By.id("pass")).sendKeys("123456");
        driver.findElement(By.xpath("//button[contains(text(),'تسجيل الدخول')]")).click();
        Thread.sleep(3000);
    }

    public void choosePOS() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.xpath("//i[@class='fa bi bi-pencil-fill']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='UnAuthorized.']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[contains(text(),'الرئيسية')]")).click();
    }

    public void posPage() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("div[class='bg3 has-border ms-has-new-msg ms-panel ms-panel-hoverable ms-widget widgetEditing'] div[class='ms-panel-body']")).click();
        driver.findElement(By.xpath("//a[@class='d-flex'][contains(text(),'فاتورة المبيعات')]")).click();
    }

    public void orderrequest(int order) throws InterruptedException {
        Thread.sleep(5000);
        if (order == 1) {
            WebElement ta3mya = driver.findElement(By.xpath("//div[contains(@class,'product-card') and .//div[text()=' طعمية ']]"));
            for (int i = 0; i < 10; i++) {
                ta3mya.click();
            }
            System.out.println("you ordered ta3mya");
            Thread.sleep(2000);
        } else if (order == 2) {
            WebElement mesaka3a = driver.findElement(By.xpath("//div[contains(@class,'productName') and normalize-space(text())='مسقعة']\n"));
            for (int i = 0; i < 10; i++) {

                mesaka3a.click();
            }
            System.out.println("you ordered mesak3a");
        } else if (order == 3) {
            driver.findElement(By.xpath("//a[normalize-space()='Western']")).click();
            WebElement pastaredsouse = driver.findElement(By.xpath("//div[contains(@class,'productName') and normalize-space(text())='Pasta Red Sauce']\n"));
            for (int i = 0; i < 3; i++) {

                pastaredsouse.click();
            }
            System.out.println("you ordered pasta");

        }

        driver.findElement(By.id("ct-tab")).click();
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

}

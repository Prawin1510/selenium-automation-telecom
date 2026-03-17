import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddCustomerTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "D:/New folder/Installation/Chrome driver/chromedriver-win64/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/telecom/index.html");
        driver.manage().window().maximize();
    }

    @Test
    public void addCustomerTest() throws InterruptedException {

        // Click Add Customer
        driver.findElement(By.linkText("Add Customer")).click();

        // Select Done
        driver.findElement(By.xpath("//label[text()='Done']")).click();

        // Fill form
        driver.findElement(By.id("fname")).sendKeys("John");
        driver.findElement(By.id("lname")).sendKeys("Doe");
        driver.findElement(By.id("email")).sendKeys("johndoe@gmail.com");
        driver.findElement(By.name("addr")).sendKeys("Chennai");
        driver.findElement(By.id("telephoneno")).sendKeys("9876543210");

        // Submit
        driver.findElement(By.name("submit")).click();

        Thread.sleep(3000); // simple wait (ok for beginners)
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
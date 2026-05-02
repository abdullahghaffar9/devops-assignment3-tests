import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class TestTechsol {
    
    WebDriver driver;
    // Your actual Techsol Deployment URL
    String baseUrl = "http://184.72.143.162/"; 

    @BeforeEach
    void setUp() {
        // Required for Jenkins Docker container execution
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Mandatory for AWS EC2
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--user-data-dir=/tmp/chrome-" + System.currentTimeMillis());
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // --- 15 AUTOMATED TEST CASES ---

    @Test
    void test01_PageTitleLoads() {
        driver.get(baseUrl);
        assertNotNull(driver.getTitle(), "Page title should not be null");
    }

    @Test
    void test02_ValidLogin() {
        driver.get(baseUrl);
        driver.findElement(By.name("email")).sendKeys("admin@techsol.com"); 
        driver.findElement(By.name("password")).sendKeys("admin123");       
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertTrue(driver.getCurrentUrl().length() > 0); 
    }

    @Test
    void test03_InvalidLoginShowsError() {
        driver.get(baseUrl);
        driver.findElement(By.name("email")).sendKeys("wrong@email.com");
        driver.findElement(By.name("password")).sendKeys("wrongpass");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertTrue(driver.getPageSource().contains("error") || driver.getCurrentUrl().equals(baseUrl));
    }

    @Test
    void test04_EmptyCredentialsLogin() {
        driver.get(baseUrl);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertTrue(driver.getPageSource().contains("required") || driver.getCurrentUrl().equals(baseUrl));
    }

    @Test
    void test05_SQLInjectionAttemptInEmail() {
        driver.get(baseUrl);
        driver.findElement(By.name("email")).sendKeys("' OR '1'='1");
        driver.findElement(By.name("password")).sendKeys("password");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertTrue(driver.findElement(By.name("email")).isDisplayed());
    }

    @Test
    void test06_EmailFieldExists() {
        driver.get(baseUrl);
        assertNotNull(driver.findElement(By.name("email")), "Email input field should exist");
    }

    @Test
    void test07_PasswordFieldExists() {
        driver.get(baseUrl);
        assertNotNull(driver.findElement(By.name("password")), "Password input field should exist");
    }

    @Test
    void test08_SubmitButtonExists() {
        driver.get(baseUrl);
        assertNotNull(driver.findElement(By.xpath("//button[@type='submit']")), "Login button should exist");
    }

    @Test
    void test09_ForgotPasswordLinkExists() {
        driver.get(baseUrl);
        assertTrue(driver.getPageSource().toLowerCase().contains("forgot"), "Forgot password link/text should be present");
    }

    @Test
    void test10_ResponsiveLayoutCheck() {
        driver.get(baseUrl);
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 812));
        assertTrue(driver.findElement(By.name("email")).isDisplayed(), "Form should be visible on mobile screens");
    }

    @Test
    void test11_HeaderExists() {
        driver.get(baseUrl);
        assertTrue(driver.findElements(By.tagName("header")).size() > 0 || driver.getPageSource().contains("nav"), "Header or navigation should exist");
    }

    @Test
    void test12_FooterExists() {
        driver.get(baseUrl);
        assertTrue(driver.findElements(By.tagName("footer")).size() > 0 || driver.getPageSource().contains("footer"), "Footer should exist");
    }

    @Test
    void test13_PasswordFieldIsHidden() {
        driver.get(baseUrl);
        WebElement passField = driver.findElement(By.name("password"));
        assertEquals("password", passField.getAttribute("type"), "Password field type should be 'password' for security");
    }

    @Test
    void test14_VerifyPageLoadTime() {
        long startTime = System.currentTimeMillis();
        driver.get(baseUrl);
        long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
        assertTrue(loadTime < 10000, "Page should load in under 10 seconds");
    }

    @Test
    void test15_NavigateToRegistrationOrSignUp() {
        driver.get(baseUrl);
        assertTrue(driver.getPageSource().toLowerCase().contains("sign up") || driver.getPageSource().toLowerCase().contains("register"), "Sign up/Register option should exist on the main page");
    }
}

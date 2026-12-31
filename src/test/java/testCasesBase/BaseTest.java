package testCasesBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLOutput;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;

public class BaseTest {
    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Master", "Sanity", "Regression", "DDT"})
    @Parameters({"os", "browser"})
    public void setUp(String os, String br) throws IOException {
        p = new Properties();
        FileReader file = new FileReader("./src/test/resources/config.properties");
        p.load(file);

        logger = LogManager.getLogger(this.getClass());

        if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
            switch (br.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "microsoftedge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "internetexplorer":
                    driver = new InternetExplorerDriver();
                    break;
                default:
                    System.out.println("Invalid browser name...");
                    return;
            }
        }
        if (p.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            //os
            switch (os.toLowerCase()) {
                case "window":
                    capabilities.setPlatform(Platform.WIN11);
                    break;
                case "mac":
                    capabilities.setPlatform(Platform.MAC);
                    break;
                case "linux":
                    capabilities.setPlatform(Platform.LINUX);
                    break;
                default:
                    System.out.println("No matching os");
                    return;
            }
            //br
            switch (br.toLowerCase())
            {
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "microsoftedge":
                    capabilities.setBrowserName("microsoftedge");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                case "internetexplorer":
                    capabilities.setBrowserName("internetexplorer");
                    break;
                default:
                    System.out.println("No matching brower");
                    return;
            }

            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups = {"Master", "Sanity", "Regression", "DDT"})
    public void tearDown() {
        driver.quit();
    }

    public String randomName() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomEmail() {
        String name = RandomStringUtils.randomAlphabetic(5);
        String number = RandomStringUtils.randomNumeric(3);
        return name + number + "@gmail.com";
    }

    public String randomTelephoneNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomPassword() {
        String name = RandomStringUtils.randomAlphabetic(3);
        String number = RandomStringUtils.randomNumeric(3);
        return name + "@" + number;
    }

    public String captureScreen(String tname) throws IOException {

        if (driver == null) {
            System.out.println("Driver is null - screenshot skipped for: " + tname);
            return null;
        }

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;

    }


}

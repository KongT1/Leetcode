package demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;


public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest()
    {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    
    public  void testCase01(){
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");
        String text=driver.getCurrentUrl();
        if(text.contains("leetcode")){
            System.out.println("Testcase01 passed");
        }
        else{
           System.out.println("Testcase01 failed"); 
        }
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException{
        boolean flag=true;
       // List<WebElement> elements = new ArrayList<>() ;
        List<String> ED=new ArrayList<>();
        System.out.println("Start Test case: testCase02");
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement question=driver.findElement(By.xpath("//a[@href='/problemset/']"));
        //WebElement question=driver.findElement(By.linkText("View Questions "));
        question.click();
        wait.until(ExpectedConditions.urlContains("problemset"));
        //Thread.sleep(4000);
        String text=driver.getCurrentUrl();
        if(text.contains("problemset")){
           System.out.println("Problem page URL check passed"); 
           for(int i=1;i<=5;i++){
                WebElement elt=driver.findElement(By.xpath("//a[@id='"+i+"']/div/div[2]/div[1]/div/div"));
                String details=elt.getText();
                String[] exactDetail=details.split("\\. ");
                ED.add(exactDetail[1]);
                System.out.println(exactDetail[1]);
               // elements.add(elt);


           }
           //for(WebElement elt:elements)
           for(int i=0;i<ED.size();i++){
                
               WebElement elt=driver.findElement(By.xpath("//a[@id='"+(i+1)+"']/div/div[2]/div[1]/div/div"));
                 elt.click();
                //Thread.sleep(2000);
                wait.until(ExpectedConditions.titleContains(ED.get(i)));
                String title =driver.getTitle();
                String detail=ED.get(i);
                if(!title.contains(detail)){
                    System.out.println("Testcase02 failed"); 
                    flag=false ;
                }
                driver.navigate().back();
               // Thread.sleep(3000);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='"+(i+1)+"']/div/div[2]/div[1]/div/div")));

           }
        }
        else{
            System.out.println("Problem page URL check failed"); 
        }

        if(flag){
           System.out.println("Testcase02 passed"); 
        }


        System.out.println("end Test case: testCase02");
    }

    public void testCase03(){
        System.out.println("Start Test case: testCase03");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement elt=driver.findElement(By.xpath("//a[@id='"+1+"']/div/div[2]/div[1]/div/div"));
        elt.click();
        wait.until(ExpectedConditions.urlContains("two-sum"));
        if(driver.getCurrentUrl().contains("two-sum")){
            System.out.println("Testcase03 passed");
        }
        else{
            System.out.println("Testcase03 failed");
        }
        
        System.out.println("end Test case: testCase03");
    }

    public void testCase04(){
        System.out.println("Start Test case: testCase04");
        //**Description: ** Check the submissions tab and verify if it displays "Register or Login"
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement elt=driver.findElement(By.xpath("//div[@data-layout-path='/ts0/tb3']"));
        elt.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Register or Log in")));
        WebElement textE=driver.findElement(By.linkText("Register or Log in"));
        String text=textE.getText();
        if(text.equals("Register or Log in")){
            System.out.println("\"Register or Login\" is displayed when you click on the submissions tab.");
            System.out.println("Testcase04 passed");
        }
        else{
            System.out.println("Testcase04 failed");
        }
        System.out.println("end Test case: testCase04");
    }

}

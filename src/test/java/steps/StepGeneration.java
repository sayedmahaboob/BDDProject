package steps;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;


public class StepGeneration {
	WebDriver driver;
	@Before
	public void setUp() {
		System.out.println("Browser has started and application is launched");
		
	}
	@After
	public void tearDown() {
		driver.quit();
	}
	@Given("user starts {string} browser")
	public void user_starts_browser(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		} 
	}

	@Given("user launch app using url {string}")
	public void user_launch_app_using_url(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	    

	@When("user enters text {string} in textbox using xpath {string}")
	public void user_enters_text_in_textbox_using_xpath(String username, String xpath) {
	    driver.findElement(By.xpath(xpath)).sendKeys(username);
	}
	@When("user enters text {string} in passwordtextbox using xpath {string}")
	public void user_enters_text_in_passwordtextbox_using_xpath(String password, String xpath) {
	    driver.findElement(By.xpath(xpath)).sendKeys(password);
	}

	@When("user clicks button using xpath {string}")
	public void user_clicks_button_using_xpath(String xpath) {
		driver.findElement(By.xpath(xpath)).click();
	}
	    

	@Then("user verifies title to be {string}")
	public void user_verifies_title_to_be(String exptTitle) {
	   Assert.assertEquals(exptTitle,driver.getTitle());
	}
	@When("user clicks link using xpath {string}")
	public void user_clicks_link_using_xpath(String xpath) {
		driver.findElement(By.xpath(xpath)).click();
		
	    
	}
	@When("user enters details in registration form")
	public void user_enters_details_in_registration_form(DataTable dataTable) {
		List<List<String>> allLists=dataTable.asLists();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(allLists.get(0).get(0));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(allLists.get(0).get(1));
		driver.findElement(By.xpath("//input[@name='re_password']")).sendKeys(allLists.get(0).get(2));
		driver.findElement(By.xpath("//input[@name='full_name']")).sendKeys(allLists.get(0).get(3));
		driver.findElement(By.xpath("//input[@name='email_add']")).sendKeys(allLists.get(0).get(4));
		driver.findElement(By.xpath("//input[@name='captcha']")).sendKeys(allLists.get(0).get(5));
		
		
	    
	}
	@When("user enters details in registration form2")
	public void user_enters_details_in_registration_form2(DataTable dataTable) {
		List<Map<String, String>> allMaps=dataTable.asMaps();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(allMaps.get(0).get("username"));
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(allMaps.get(0).get("password"));
		driver.findElement(By.xpath("//input[@name='re_password']")).sendKeys(allMaps.get(0).get("repassword"));
		driver.findElement(By.xpath("//input[@name='full_name']")).sendKeys(allMaps.get(0).get("fullname"));
		driver.findElement(By.xpath("//input[@name='email_add']")).sendKeys(allMaps.get(0).get("email"));
		driver.findElement(By.xpath("//input[@name='captcha']")).sendKeys(allMaps.get(0).get("captcha"));
	    
	}

}


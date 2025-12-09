package com.salesforce.steps;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.salesforce.base.BasePage;
import com.salesforce.base.BaseTest;
import com.salesforce.pages.CreateAccountPage;
import com.salesforce.pages.HomePage;
import com.salesforce.pages.MyProfilePage;
import com.salesforce.pages.MysettingPage;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class steps extends BaseTest{
	
	BasePage page; 
	
    
	@Given("user launch the application")
	public void user_launch_the_application() {
		driver=launchapplication();	
	}
	
	@Given("user is on {string}")
	public void user_is_on(String pagename) {
		String packagename="com.salesforce.pages";
		   String fullpath=packagename+"."+pagename;
		   try {
			   page=(BasePage)Class.forName(fullpath).getDeclaredConstructor(WebDriver.class).newInstance(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	@When("user enter into textbox {string} {string}")
	public void user_enter_into_textbox(String elementName, String inputData) {
		String value = filereader.GetProperty(inputData);
		//page.enterintotextbox(elementName, value);		
		if(value==null ||value.isEmpty()) {
			value=inputData;
		}
		page.enterintotextbox(elementName, value);
	}
	
	@When("user leaves the password fields empty")
	public void user_leaves_the_password_fields_empty() {
	    WebElement passwordfield=page.getElement("password");
	    passwordfield.clear();
	}
	
	@Then("verify the error message {string} {string}")
	public void verify_the_error_message(String elementName, String expectedtext) {
	   page.verifytext(elementName, expectedtext);
	}
	
	
	
	@Then("user click on login Button {string}")
	public void user_click_on_login_button(String elementName) {
	   page.clickbutton(elementName);
	}
	
	@Then("user wait for {int} seconds")
	public void user_wait_for_seconds(Integer int1) throws InterruptedException {
	    Thread.sleep(20000);
	}
	
	
	@Then("user click on verify button {string}")
	public void user_click_on_verify_button(String elementName) {
	    page.clickbutton(elementName);
	}
	@Then("verify the home tab selected {string} {string}")
	public void verify_the_home_tab_selected(String elementName, String expectedtext) {
	   page.waitforwebelement(elementName);
	   page.verifytext(elementName, expectedtext);
	}
	
	@Then("verify textfield is empty {string}")
	public void verify_textfield_is_empty(String element) {
	    String value = page.getTextboxValue(element);
	    Assert.assertTrue(value.isEmpty(), element + " is NOT empty. Actual: " + value);
	}
	
	@When("user selects time {string} {string} {string}")
	public void user_selects_time(String container, String optionKey, String time) {
	    page.selectTime(container, optionKey, time);
	}
	
	@Then("user verifies {string} contains {string}")
	public void user_Verifies_Field_Contains(String fieldName, String expectedValue) {
	    String actualValue = page.getTextboxValue(fieldName); 
	    Assert.assertTrue(actualValue.contains(expectedValue));	        
	}
	
	@Then("user verify the link {string} is clickable with expected name {string}")
	public void user_verify_the_link_is_clickable_with_expected_name(String elementKey, String expectedText) {
		String actualtext=page.isOtherEventDisplayedAndClickable(elementKey, expectedText);
		Assert.assertEquals(actualtext, expectedText);
	}
   
	String storedHomeName;
	@Then("get homepage username from {string}")
	public void getHomePageUsername(String elementName) {
		page.waitforwebelement(elementName);
	    storedHomeName = page.verifyname(elementName);
	}
	@Then("verify profile username matches stored homepage username {string}")
	public void verifyProfileUsername(String profileElement) {
	    String profileName = page.verifyname(profileElement);
	    page.waitforwebelement(profileElement);
	    Assert.assertEquals(profileName, storedHomeName,
	            "Profile username does not match homepage username!");
	}

	@Given("user launch the application without Credentials by this url")
	public void user_launch_the_application_without_credentials_by_this_url() {
	    driver=launchapplicationwithoutcredentials();
	}
	
	@Then("click on usermenu {string}")
	public void click_on_usermenu(String elementName) {
	   page.waitforwebelement(elementName);
	   page.clickbutton(elementName);
	}
	@Then("click on logout {string}")
	public void click_on_logout(String elementName) {
		page.waitforwebelement(elementName);
		page.clickbutton(elementName);
	}
	@Then("verify the username from textbox {string} {string}")
	public void verify_the_username_from_textbox(String elementName, String expectedtext) {
		page.waitForText(elementName,expectedtext);
		page.verifytext(elementName, expectedtext);
	}
	
	@Then("check on checkbox {string}")
	public void check_on_rememberme_checkbox(String elementName) {
	    WebElement checkbox = page.getElement(elementName);
	    if(!checkbox.isSelected()) {
	        checkbox.click();
	    }
	}
	
	@Then("verify check on rememberme {string}")
	public void verify_check_on_rememberme(String elementName) {
		WebElement checkbox = page.getElement(elementName);
	    Assert.assertTrue(checkbox.isSelected(), "Remember Me checkbox is not selected!");
	}
	
	@Then("click on the forgot password {string}")
	public void click_on_the_forgot_password(String elementName) {
		page.clickbutton(elementName);
	   
	}

	@Then("verify forgot password page displayed {string}")
	public void verify_forgot_password_page_displayed(String elementName) {
		page.waitforwebelement(elementName);
		WebElement forgotpwdtxtbox=page.getElement(elementName);
		Assert.assertTrue(forgotpwdtxtbox.isDisplayed(),"The forgot password page is not displayed");
	}
	

	@Then("user menu verify dropdown list {string}")
	public void user_menu_verify_dropdown_list(String optionsKey, DataTable table) {
	    List<String> expectedValues = table.asList(String.class);

	    // Call generic method
	    List<String> actualValues = page.getuserDropdownOptions("usermenu", optionsKey);

	    // Assert equality
	    Assert.assertEquals(actualValues, expectedValues, "Dropdown values do not match!");
	}
	
@When("click on the my profile {string}")
public void click_on_the_my_profile(String elementName) {
    page.clickbutton(elementName);
}

@When("click on {string}")
public void click_on(String elementName) {
	page.clickbutton(elementName);
}

@Then("user switch to the frame {string}")
public void user_switch_to_the_frame(String framename) {
   page.switchToFrame(framename);
}

@When("user click on {string}")
public void user_click_on(String elementName) {
	page.waitforwebelement(elementName);
    page.clickbutton(elementName);
}

@Then("verify the Account name {string} {string}")
public void verify_the_account_name(String elementName, String expectedValue) {
	String actual=page.verifyaccname(elementName);
	Assert.assertEquals(actual, expectedValue);
}

@Then("verify the name {string} {string}")
public void verify_the_name(String elementName, String expectedtext) {
	page.verifytext(elementName, expectedtext);
}

@Then("user switch to default content")
public void user_switch_to_default_content() {
	page.switchToDefaultContent();
}

@Then("verify the uploaded {string} {string}")
public void verify_the_uploaded(String elementName, String expectedtext) {
	String actual =  page.verifyname(elementName);
	Assert.assertEquals(actual, expectedtext);
}

@When("user enter the file path {string} {string}")
public void user_enter_the_file_path(String elementName, String filepath) {
   page.enterFilePath(elementName, filepath);
}

@When("user hover on {string}")
public void user_hover_on(String elementName) {
	page.hover(elementName);
}

@When("user click on photo {string}")
public void user_click_on_photo(String elementKey) {
    WebElement element = page.getElement(elementKey);  
    page.waitforelement(element);                   
    page.clickUsingJS(element);                      
}
@Then("wait for {int} sec")
public void wait_for_seconds(int seconds) {
    try {
        Thread.sleep(seconds * 1000); 
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}

@When("user crop the profile photo")
public void user_crop_the_profile_photo() {
    page.dragElementByOffset("cropArea", 50, 50);
}

@Then("user select dropdown value {string} {string}")
public void user_select_dropdown_value(String elementName, String value) {
   page.selectByvalue(elementName,value);
}

@Then("user selects name {string} from {string}")
public void user_selects_name_from(String valueToSelect, String dropdownLocatorKey) {
   page.selectByVisibleText(dropdownLocatorKey, valueToSelect);
}

@Then("user verify the dropdown value selected {string}")
public void user_verify_the_dropdown_value_selected(String expectedValue) {
    String actual = page.getSelectedOptionText("drpdwmleads");
    Assert.assertEquals(actual, expectedValue);
}

@Then("verify popup {string}")
public void verify_popup(String title) {
    page.verifynewPopup(title);
}

@Then("verify login page")
public void verify_login_page() {
	String actualurl=driver.getCurrentUrl();
	String expectedurl="salesforce.com";
	Assert.assertTrue(actualurl.contains(expectedurl));
}

@Then("user clicks on all tab icon {string}")
public void user_clicks_on_all_tab_icon(String elementname) {
	page.waitforwebelement(elementname);
    page.clickbutton(elementname);
}

@Then("user clicks on accounts link on homepage {string}")
public void user_clicks_on_accounts_link_on_homepage(String elementname) {
	page.waitforwebelement(elementname);
	page.clickbutton(elementname);
}

@Then("user click on checkbox {string}")
public void user_click_on_checkbox(String elementname) {
	page.checkboxxhecked(elementname);
}
@Then("user accepts the alert")
public void user_accepts_the_alert() {
	page.alertbox();
}
@Then("user verify the tab {string} is removed")
public void userVerifyTabRemoved(String tabName) {
    boolean removed = page.isTabRemoved(tabName);
    Assert.assertTrue(removed, "Tab '" + tabName + "' is still present on the HomePage");
}

@When("user selects value from subject combo window {string}")
public void userSelectsValueFromSubjectComboWindow(String childWindow) {
    page.handlesubjectcomboWindow(childWindow);
}

@Then("verify dropdown list {string}")
public void verify_dropdown_list(String dropdownName,DataTable dataTable) {
	List<String> expectedValues = dataTable.asList(String.class);
    List<String> actualValues = page.getDropdownOptions(dropdownName); // now works
    Assert.assertEquals(actualValues, expectedValues, "Dropdown values do not match!");
}

@When("user selects date {int} weeks from today in field {string}")
public void user_selects_date_in_field(int weeks, String fieldKey) {
    page.selectDateAfterWeeks(fieldKey, weeks);
}

@When("user selects date after {string} by weeks {string}")
public void user_selects_date_after_by_weeks(String dateFieldKey, String weeks) {
    int weeksToAdd = Integer.parseInt(weeks);
    page.selectDateAfterWeeks(dateFieldKey, weeksToAdd);
}

@Then("user should see event {string} displayed")
public void user_should_see_event_displayed(String eventKey) {

    // Get all matching elements (dynamic locator)
    List<WebElement> events = page.getElements(eventKey);

    // Assert visible & clickable
    Assert.assertFalse(events.isEmpty(), "Event not found: " + eventKey);
    Assert.assertTrue(events.get(0).isDisplayed(), "Event is not displayed");
    Assert.assertTrue(events.get(0).isEnabled(), "Event is not clickable");
}

	@After
	public void teardown(Scenario scenario) {
		if (driver != null) {
	        try {
	            // Take screenshot and attach to scenario
	            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	            scenario.attach(screenshot, "image/png", scenario.getName());
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            driver.quit();
	            driver = null;
	        }
	    }

	}
	
}

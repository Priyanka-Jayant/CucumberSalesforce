package com.salesforce.base;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class BasePage {
protected WebDriver driver;
private String parentWindow;
public void setParentWindowHandle(String parent) {
    this.parentWindow = parent;
}
public String getParentWindowHandle() {
    return parentWindow;
}
	
	protected Map<String, By> objectrepo = new HashMap<String, By>();
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
	}

	public void addObject(String Element,By by) {
		 objectrepo.put(Element, by);
	}
	
	public WebElement getElement(String elementName) {
		By by=objectrepo.get(elementName);
		return driver.findElement(by);
	}
	
	public List<WebElement> getElements(String locator) {
	    return driver.findElements(By.xpath(locator));
	}
	
	public void enterintotextbox(String elementName,String inputData) {
		WebElement element=getElement(elementName);
		element.clear();
		element.sendKeys(inputData);
	}
	
	public void clickbutton(String elementName) {
		WebElement element=getElement(elementName);
		element.click();
	}
	
	public WebElement waitforwebelement(String elementName) {
	    By by = objectrepo.get(elementName); // get locator from repository
	    if (by == null) {
	        throw new RuntimeException(
	            "Element '" + elementName + "' not found in object repository!"
	        );
	    }
	    WebDriverWait wait = new WebDriverWait(driver,15);
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	
	public String getTextboxValue(String fieldName) {
	    WebElement element = getElement(fieldName);
	    return element.getAttribute("value").trim();
	}
	
	public void waitforelement(WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver,15);
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public WebElement waitForElementToBeClickable(String elementKey) {
	    By locator = getLocator(elementKey); 
	    WebDriverWait wait = new WebDriverWait(driver, 20);
	    return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public String verifyaccname(String elementName) {
	    WebElement element = getElement(elementName);  // get WebElement from key
	    Select sel = new Select(element);
	    return sel.getFirstSelectedOption().getText();
	}
	
	public void verifytext(String elementName,String expectedtext) {
		WebElement element=getElement(elementName);
		String actualname=element.getText();
		Assert.assertEquals(actualname, expectedtext);
	}
	
	
	
	public By getLocator(String elementName) {
	    return objectrepo.get(elementName);  
	}
	
	
	public void waitForText(String elementName, String expectedText) {
	    WebDriverWait wait = new WebDriverWait(driver, 20);
	    wait.until(ExpectedConditions.textToBePresentInElementLocated(
	    		getLocator(elementName), expectedText));
	}
	
	 public void switchToFrame(String elementName) {
		 WebElement frameElement = getElement(elementName);
		 WebDriverWait wait = new WebDriverWait(driver, 15);
		 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	 }
	 
	 public void switchToDefaultContent() {
		 driver.switchTo().defaultContent();
	 }
	 
	 public String verifyname(String elementname) {
		 WebElement NameElement = getElement(elementname);
		 String value=NameElement.getText().trim();
		 return value;	   
	 }
	
	 /*public String getLastNameValue() {
	        //waitforwebelement(contactLastName);
	        return contactLastName.getAttribute("value").trim();
	    }*/
	 	 
	 public List<String> getDropdownOptions(String elementName) {
		WebElement dropdown = getElement(elementName);
		 Select select = new Select(dropdown);		   
		  List<String> actualValues = new ArrayList<>();
		    for (WebElement option :select.getOptions()) {
		        actualValues.add(option.getText().trim());
		    }
		    return actualValues; 
		}
	 
	 public List<String> getuserDropdownOptions(String dropdownKey, String optionsKey) {
		    // Wait for the dropdown button to be visible
		    WebElement dropdown = getElement(dropdownKey);
		    waitforelement(dropdown);

		    // Click to open the menu
		    dropdown.click();

		    // Wait for options to be visible
		    List<WebElement> options = getElements(optionsKey);
		    //waitforwebelements(options);

		    // Collect text
		    List<String> optionTexts = new ArrayList<>();
		    for (WebElement option : options) {
		        optionTexts.add(option.getText().trim());
		    }

		    System.out.println("Dropdown items found: " + optionTexts);
		    return optionTexts;
		}
	 
	 public boolean isTabRemoved(String tabName) {	    
		    List<WebElement> tabs = getElements(tabName);
		    return tabs.isEmpty();
		}
	 
	 public boolean verifyUploaded(String elementname) {
		    try {
		        WebElement successMsg = getElement(elementname);
		        return successMsg.isDisplayed();
		    } catch (Exception e) {
		        return false;
		    }
		}
	 
	 public void checkboxxhecked(String elementname) {
		 WebElement checkbox = waitforwebelement(elementname);
		 if (!checkbox.isSelected()) {
		       checkbox.click();
		 }
	 }
	 
	 public void alertbox() {
		 driver.switchTo().alert().accept();
		 
	 }
	 
	 public void enterFilePath(String elementName, String fileName) {
		 String filePath = new File("photo/" + fileName).getAbsolutePath();
		    WebElement fileInput = waitforwebelement(elementName);
		    fileInput.sendKeys(filePath);
		}
	 
	 public void clickUsingJS(WebElement element){
		    JavascriptExecutor js=(JavascriptExecutor)driver;
		    js.executeScript("arguments[0].click();", element);
		}
	 
	 public void hover(String elementName) {
		    WebElement el = waitforwebelement(elementName);
		    Actions action = new Actions(driver);
		    action.moveToElement(el).perform();
		}
	 
	 public void dragElementByOffset(String elementKey, int xOffset, int yOffset) {
		    WebElement element = getElement(elementKey);
		    Actions action = new Actions(driver);
		    action.clickAndHold(element)
		          .moveByOffset(xOffset, yOffset)
		          .release()
		          .perform();
		}
	 
	 public void selectByvalue(String key, String value) {
		    WebElement element = getElement(key);
		    Select dropdown = new Select(element);
		    dropdown.selectByValue(value);
		}
	 
	 public void selectByVisibleText(String elementName, String visibleText) {
		    WebElement dropdown = getElement(elementName);
		    Select select = new Select(dropdown);
		    select.selectByVisibleText(visibleText);
		}
	 
	 public String getSelectedOptionText(String elementName) {
		    WebElement dropdown = getElement(elementName);
		    Select select = new Select(dropdown);
		    return select.getFirstSelectedOption().getText();
		}
	 
	 
	 public void verifynewPopup(String tittle) {
		    String parentWindow = driver.getWindowHandle();

		    Set<String> allWindows = driver.getWindowHandles();
		    for (String win : allWindows) {
		        if (!win.equals(parentWindow)) {
		            driver.switchTo().window(win);
		            break;
		        }
		    }
	   
		    String popupTitle = driver.getTitle();
		    Assert.assertTrue(popupTitle.contains(tittle));	    
		}
 
	 public void handlesubjectcomboWindow( String childwindow) {
			
			WebDriverWait wait=new WebDriverWait(driver,20);
		    //wait.until(ExpectedConditions.elementToBeClickable(lookupIcon)).click();

		    String parent = driver.getWindowHandle();

		    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		    for (String win : driver.getWindowHandles()) {
		        if (!win.equals(parent)) {
		            driver.switchTo().window(win);
		            break;
		        }
		    }

		    WebElement childwindowoption = getElement(childwindow);
		    wait.until(ExpectedConditions.elementToBeClickable(childwindowoption)).click();
		    
	        wait.until(ExpectedConditions.numberOfWindowsToBe(1));
		    driver.switchTo().window(parent);	   
		}
	 
	 public void selectTime(String containerKey, String optionkey, String expectedTime) {
		 WebElement container = getElement(containerKey);  
		 waitforelement(container);

		    By childLocator = getLocator(optionkey);  // get the By locator

		    List<WebElement> options = container.findElements(childLocator); 

		    for (WebElement option : options) {
		        if (option.getText().trim().equalsIgnoreCase(expectedTime)) {
		            option.click();
		            return;
		        }
		    }
		}
	 
	 public String isOtherEventDisplayedAndClickable(String elementKey, String expectedText) {                               
	 WebElement element = getElement(elementKey);             //finds the actual element on the page using the locator
	 waitforelement(element);                                 //checing is it visible
	 waitForElementToBeClickable(elementKey);		
     return element.getText().trim();	  
	    }
	 
	 public void selectDateAfterWeeks(String dateFieldKey, int weeksToAdd) {
		    WebElement dateField = getElement(dateFieldKey);  // fetch element dynamically
		    waitforelement(dateField);                        // wait until visible
		    dateField.clear(); 
		    String formattedDate = getDateAfterWeeks(weeksToAdd);
		    dateField.sendKeys(formattedDate);
		    //LocalDate targetDate = LocalDate.now().plusWeeks(weeksToAdd);  
		    //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		   // String formattedDate = targetDate.format(formatter);           
		    //dateField.sendKeys(formattedDate);  
		    
		}
	 
	 public String getDateAfterWeeks(int weeks) {
		    LocalDate target = LocalDate.now().plusWeeks(weeks);
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		    return target.format(formatter);
		}
	 
	 
	 
	 public boolean isOtherEventDisplayedForToday(String element,String expectedtext) {
		 List<WebElement> elementName=getElements(element);
			for(WebElement calevent : elementName) {
				String text = calevent.getText().trim();
				if(text.equalsIgnoreCase(expectedtext)) {
					return true;
				}
				}
			return false;
			}
	 }
	 
	
	 
	 /* public void ensureTabAndClickDown(String tabName, String selectedTabsId, String availableTabsId, String addArrowBtnId, String downArrowBtnId) {
		    
		    // Locate elements dynamically using the IDs passed from feature file
		    WebElement drpdwnSelectedTabs = driver.findElement(By.id(selectedTabsId));
		    waitforelement(drpdwnSelectedTabs);
		    WebElement drpdwnAvailableTabs = driver.findElement(By.id(availableTabsId));
		    waitforelement(drpdwnAvailableTabs);
		    WebElement addArrowBtn = driver.findElement(By.id(addArrowBtnId));
		    waitforelement(addArrowBtn);
		    WebElement downArrowBtn = driver.findElement(By.id(downArrowBtnId));
		    waitforelement(downArrowBtn);

		    // Step 1: Check if tab is already in selected tabs
		    Select selected = new Select(drpdwnSelectedTabs);
		    for (WebElement option : selected.getOptions()) {
		        if (option.getText().trim().equals(tabName)) {
		            option.click();
		            downArrowBtn.click();
		            return;
		        }
		    }

		    // Step 2: Check available tabs to add
		    Select available = new Select(drpdwnAvailableTabs);
		    WebElement addTab = null;
		    for (WebElement tab : available.getOptions()) {
		        if (tab.getText().trim().equals(tabName)) {
		            addTab = tab;
		            break;
		        }
		    }

		    if (addTab != null) {
		        addTab.click();
		        addArrowBtn.click();
		    }

		    // Step 3: Move the tab down in selected tabs
		    Select updated = new Select(drpdwnSelectedTabs);
		    for (WebElement option : updated.getOptions()) {
		        if (option.getText().trim().equals(tabName)) {
		            option.click();
		            downArrowBtn.click();
		            return;
		        }
		    }
		}
	 
} 
	 public void newWindowOpen() {
		 WebDriverWait wait=new WebDriverWait(driver,20);
		 // wait.until(ExpectedConditions.elementToBeClickable(lookupIcon)).click();

		    String parent = driver.getWindowHandle();

		    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		    for (String win : driver.getWindowHandles()) {
		        if (!win.equals(parent)) {
		            driver.switchTo().window(win);
		            break;
		        }
		    }

		   // wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
	 }
	 
	 public void switchTopopupFrame(String elementName) {
		    WebElement frameElement = getElement(elementName); // resolve WebElement from name
		    WebDriverWait wait = new WebDriverWait(driver, 20);
		    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
		}
	 

	 public void getAccnamefromtable(String frameName,String table,List<WebElement> noRecordMsg,int rowNum) {
		 WebDriverWait wait = new WebDriverWait(driver, 20);

		    WebElement frame = getElement(frameName);
		    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
		    WebElement tablename = getElement(table);
		   // List<WebElement>noRecordList  = getElements(noRecordMsgName);
		 
		 
       
		 if (noRecordMsg.size()>0) {
			    System.out.println("YES, we found 'No records message'.");
		 } else
		 {
			 wait.until(ExpectedConditions.visibilityOf(table));

			    WebElement row = table.findElement(By.xpath(".//tbody/tr[" + rowNum + "]"));
			    WebElement link = row.findElement(By.xpath(".//th/a"));
			    
			   wait.until(ExpectedConditions.elementToBeClickable(link)).click();
				}
		 
		 }
	 

  public void switchtoparent() {
	  driver.switchTo().window(parentWindow);
	  driver.switchTo().defaultContent();
  }
	 
	/* public void handleLookupWindow(WebElement lookupIcon, WebElement frame, WebElement table, int rowNum, List<WebElement> noRecordMsg ) {

			WebDriverWait wait=new WebDriverWait(driver,20);
		    wait.until(ExpectedConditions.elementToBeClickable(lookupIcon)).click();

		    String parent = driver.getWindowHandle();

		    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		    for (String win : driver.getWindowHandles()) {
		        if (!win.equals(parent)) {
		            driver.switchTo().window(win);
		            break;
		        }
		    }

		    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
		    
		    if (noRecordMsg.size()>0) {
			    System.out.println("YES, we found 'No records message'.");
			} else {

		    wait.until(ExpectedConditions.visibilityOf(table));

		    WebElement row = table.findElement(By.xpath(".//tbody/tr[" + rowNum + "]"));
		    WebElement link = row.findElement(By.xpath(".//th/a"));

		    wait.until(ExpectedConditions.elementToBeClickable(link)).click();
			}
		    driver.switchTo().window(parent);
		    driver.switchTo().defaultContent();
			
		}*/


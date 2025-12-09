package com.salesforce.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.salesforce.base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
			
		addObject("fullnamelink",By.xpath("//span[@class='pageType']/h1[@class='currentStatusUserName']/a"));
		addObject("homedatelink", By.xpath("//a[contains(@href,'/00U/c?md3')]"));
		addObject("title",By.id("userNavLabel"));
		addObject("plusicon",By.id("AllTab_Tab"));
		addObject("customizebtn", By.xpath("//input[@value='Customize My Tabs']"));		
		addObject("accountstab", By.xpath("//a[contains(@title,'Accounts') or contains(text(),'Accounts')]"));
		addObject("optytab", By.xpath("//img[@alt='Opportunities']"));
		addObject("Leadstab", By.xpath("//a[@class='listRelatedObject leadBlock title']"));
		addObject("Contactstab", By.xpath("//a[@class='listRelatedObject contactBlock title']"));
		
		addObject("usermenu",By.id("userNavLabel"));
		//addObject("usermenu", By.id("userNav"));      // button to open menu
		//addObject("userMenuButton", By.id("userNav-menuItems")); 
		
		addObject("usermenuItems",By.id("userNav-menuItems"));
		addObject("UserMenuOptions",By.xpath("//div[@id='userNav-menuItems']//a"));	
		addObject("MyProfilePage",By.xpath("//a[@title='My Profile']"));
		addObject("Mysetting",By.xpath("//a[contains(text(),'My Settings')]"));
		addObject("Developerconsole",By.xpath("//a[contains(text(),'Developer Console')]"));
		addObject("logout",By.xpath("//a[contains(text(),'Logout')]"));	
		
	}
	public List<String> getUserMenuOptions() {
		//clickbutton("usermenu");
		waitforwebelement("UserMenuOptions");
	    List<WebElement> menuItems = getElements("UserMenuOptions"); 
	    
	    List<String> options = new ArrayList<>();

	    for (WebElement item : menuItems) {
	    	String text = item.getText().trim();
	        options.add(text);
	    }

	    return options;
	}
	
}

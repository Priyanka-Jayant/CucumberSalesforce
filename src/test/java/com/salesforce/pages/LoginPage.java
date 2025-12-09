package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
		
		addObject("username",By.id("username"));
		addObject("checkremberme",By.xpath("//input[@class='r4 fl mr8']"));
		addObject("password",By.id("password"));
		addObject("login",By.id("Login"));
		addObject("errormsg",By.id("error"));
		addObject("verifyButton",By.id("save"));
		addObject("savedusername",By.id("idcard-identity"));
		addObject("remembermeagain",By.id("rememberUn"));
		addObject("forgotpwdlink",By.id("forgot_password_link"));
		addObject("forgotpwdpagetxtbox",By.id("un"));
		
	}

}

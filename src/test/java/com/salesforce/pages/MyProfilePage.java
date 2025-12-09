package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.salesforce.base.BasePage;

public class MyProfilePage extends BasePage{

	public MyProfilePage(WebDriver driver) {
		super(driver);
		
		addObject("profileUserName", By.id("tailBreadcrumbNode"));
		
		addObject("Editcontact",By.xpath("//a[@class='contactInfoLaunch editLink']//img[@title='Edit Profile']"));
		addObject("contactIframe", By.id("contactInfoContentId"));
        addObject("aboutTab", By.xpath("//a[contains(text(),'About')]"));
        addObject("lastName", By.id("lastName"));
        addObject("saveAllButton", By.xpath("//input[@value='Save All']"));
        addObject("updatedlastname", By.id("tailBreadcrumbNode"));
        
        addObject("postlink", By.xpath("//span[text()='Post']"));
        addObject("postiframe", By.xpath("//iframe[contains(@class,'cke_wysiwyg_frame')]"));
        addObject("texttopost", By.xpath("//body[contains(@role,'textbox')]"));
        addObject("verifypost",By.xpath("(//span[contains(@class,'feeditemtext')]//p)[1]"));
        
        addObject("Filelink", By.xpath("//span[text()='File']"));
        addObject("uploadfile", By.id("chatterUploadFileAction"));
        addObject("chossefile", By.id("chatterFile"));
        addObject("share", By.id("publishersharebutton"));
        addObject("uploadSuccessMessage", By.xpath("//span[contains(text(),'textfile')]")); 
        
        addObject("profilePhoto",  By.className("chatter-photo"));
        addObject("overlybackgrnd",  By.xpath("//div[contains(@class,'overlayBackground')]"));
        addObject("addPhotoLink",  By.xpath("//a[text()='Add Photo']"));
        addObject("photoIframe",   By.xpath("//iframe[contains(@id,'uploadPhotoContentId')]"));
        addObject("choosePhoto",   By.id("j_id0:uploadFileForm:uploadInputFile"));
        addObject("saveBtn",       By.id("j_id0:uploadFileForm:uploadBtn"));
        addObject("cropArea",      By.className("imgCrop_selArea"));
        addObject("cropSaveBtn",   By.id("j_id0:j_id7:save"));
       
	}
	/*public void editLastName(String newLastName) {
		switchToFrame("contactIframe");
		clickbutton("aboutTab");
		enterintotextbox("lastName", newLastName);      
        clickbutton("saveAllButton");
        switchToDefaultContent();     
    }

    public String getLastName() {
        String value = getElement("updatedlastname").getText().trim();
        switchToDefaultContent();
        return value;
    }
    
    public void posttotextlink(String texttopost) {
    	switchToFrame("postiframe");
    	enterintotextbox("texttopost", texttopost);  
    	switchToDefaultContent(); 
    	clickbutton("share");
    }
    
    public void fileupload(String filepath) {
    	//switchToFrame("postiframe");
    	clickbutton("Filelink");
    	clickbutton("uploadfile");
    	enterFilePath("chossefile",filepath);
    	//switchToDefaultContent(); 
    	clickbutton("share");
    	
    }
    
    public boolean verifyFileUploaded(String filename) {
        try {
        	waitforwebelement("uploadSuccessMessage");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getPhotoSrc() {
	    return getElement("profilePhoto").getAttribute("src");
	}
    
    public void uploadProfilePhoto(String filepath) {
    	//String beforeupload=getPhotoSrc();
        hover("profilePhoto");     
        clickUsingJS(getElement("addPhotoLink"));
        switchToFrame("photoIframe");
        enterFilePath("choosePhoto", filepath);
        clickbutton("saveBtn");
        WebElement cropBox = waitforwebelement("cropArea");
        new Actions(driver).clickAndHold(cropBox).moveByOffset(50, 50).release().perform();
        clickbutton("cropSaveBtn");
        switchToDefaultContent();
        //String afterupload=getPhotoSrc();
       // String[] result=new String[]{beforeupload,afterupload};
        //return result;
    }*/
}
    




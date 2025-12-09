Feature:
Opportunities Test Cases

Background: 
Login without Credentials
Given user launch the application without Credentials by this url
#Given user launch the application
#Given user is on "LoginPage"
#When user enter into textbox "username" "username"
#And user enter into textbox "password" "password"
#Then user click on login Button "login"
#Then user wait for 20 seconds
#And user click on verify button "verifyButton"
#Given user is on "HomePage"

Scenario:
TC25_Create new contact

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "contactNewButton"
Given user is on "ContactNewPage"
When user enter into textbox "contactLastName" "svv"
When user enter into textbox "accountName" "Pri FGH"
Then user click on "contactsavebtn"
Then verify the name "verifycontactheader" "svv"


Scenario:
TC26_Create new view in the Contact Page

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "createNewViewLink"
Given user is on "ContactNewViewPage"
When user enter into textbox "viewName" "qwe321"
When user enter into textbox "uniqueViewName" "azsq312"
Then user click on "saveButton"
Then verify the Account name "verifycontactnewviewname" "qwe321"


Scenario:
TC27_Check recently created contact in the Contact Page

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user select dropdown value "drpdwnrecentlycreate" "2"
Then verify the name "verifyrecentcreateacc" "svv"

Scenario:
TC28_Check My contacts view in the Contact Page

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user select dropdown value "drpdwncontact" "00BdL00000qlQGQ"
Then user click on "gobtn"
Then verify the Account name "verifymycontact" "My Contacts"

Scenario:
TC29_View a contact in the contact Page

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "selectfirstrowlink"
Then verify the name "verifycontactheader" "svv"

Scenario:
TC30_Check the Error message for creating new view in the Contact Page 

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "createNewViewLink"
Given user is on "ContactNewViewPage"
When user enter into textbox "uniqueViewName" "bgh1"
Then user click on "saveButton"
Then verify the error message "errormsg" "Error: You must enter a value"


Scenario:
TC31_Check the Cancel button works fine in Create New View

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "createNewViewLink"
Given user is on "ContactNewViewPage"
When user enter into textbox "uniqueViewName" "ryh"
Then user click on "cancelbtn"
Then verify the name "verifycontacthome" "Home"


Scenario:
TC32_Check the Save and New button works in New Contact page

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Contactstab"
Given user is on "ContactPage"
Then user click on "contactNewButton"
Given user is on "ContactNewPage"
When user enter into textbox "contactLastName" "qryt"
When user enter into textbox "accountName" "Pri FGH"
Then user click on "contactsavendnewbtn"
Given user is on "ContactNewPage"
Then verify textfield is empty "contactLastName"
Then verify textfield is empty "accountName"






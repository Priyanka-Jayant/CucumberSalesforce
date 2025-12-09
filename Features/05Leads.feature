Feature:
Leads Test Cases

Background: 
Login without Credentials
Given user launch the application without Credentials by this url


Scenario:
TC20_check leads tab link 

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then verify the name "VerifyLeadspage" "Leads"


Scenario:
TC21_Validate View drop down list contents

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then user click on "drpdwmleads" 
Then verify dropdown list "drpdwmleads"
  | All Open Leads               |
  | My Unread Leads              |
  | Recently Viewed Leads        |
  | Today's Leads                |
  | View - Custom 1              |
  | View - Custom 2              |
  
 
  
Scenario:
TC22_Functionality of the Go Button      #comment the "background" section before executing this "scenario"

Given user launch the application
Then user is on "LoginPage"
When user enter into textbox "username" "username"
And user enter into textbox "password" "password"
Then user click on login Button "login"
Then user wait for 20 seconds
And user click on verify button "verifyButton"
#Homepage
Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then user click on "drpdwmleads"
Then user selects name "Today's Leads" from "drpdwmleads"
#logout
Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
And user click on "usermenu"
And click on "logout" 
#login
Then wait for 5 sec
Then user is on "LoginPage"
When user enter into textbox "username" "username"
And user enter into textbox "password" "password"
Then user click on login Button "login"
Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then user verify the dropdown value selected "Today's Leads"
Then user click on "gobtn"
Given user is on "TodaysLeadPage"
Then verify the Account name "verifytodaysleadpage" "Today's Leads"


Scenario:
TC23_List item Todays Leads work

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then user click on "drpdwmleads"
Then user selects name "Today's Leads" from "drpdwmleads"
Then user click on "gobtn"
Given user is on "TodaysLeadPage"
Then verify the Account name "verifytodaysleadpage" "Today's Leads"

Scenario:
TC24_Check New button on Leads Home

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "Leadstab"
Given user is on "LeadsPage"
Then user click on "leadnew"
Given user is on "LeadsNewPage"
When user enter into textbox "leadLastName" "ABCD"
When user enter into textbox "leadCompanyName" "ABCD"
Then user click on "saveButton"
Then verify the name "verifyleadaccname" "ABCD"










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
TC15_Opportunities drop down

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "optytab"
Given user is on "OpportunitiesPage"
Then user click on "drpdwnOpty" 
Then verify dropdown list "drpdwnOpty"
  | All Opportunities            |
  | Closing Next Month           |
  | Closing This Month           |
  | My Opportunities             |
  | New Last Week                |
  | New This Week                |
  | Opportunity Pipeline         |
  | Private                      |
  | Recently Viewed Opportunities|
  | Won                          |
 
 
Scenario:
TC16_Create a new Opty

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "optytab"
Given user is on "OpportunitiesPage"
Then user click on "createnewaccopty"
Given user is on "NewOpportunitiesPage"
When user enter into textbox "optyname" "Priyadddd"
When user enter into textbox "optyaccname" "Pri FGH"
When user enter into textbox "createdate" "12/25/25"
Then user select dropdown value "drpdwnstage" "Id. Decision Makers"
Then user enter into textbox "optypobability" "20"
Then user select dropdown value "drpdwnleadsrce" "Web"
When user enter into textbox "primarycmpgnsrc" "user"
Then user click on "optysave"
Then verify the name "verifyheader" "Priyadddd"



Scenario:
TC17_Test Opportunity Pipeline Report

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "optytab"
Given user is on "OpportunitiesPage"
Then user click on "optypipelinelink"
Given user is on "OpportunityPipelinePage"
Then verify the name "optypipelinepageheader" "Opportunity Pipeline"



Scenario:
TC18_Test Stuck Opportunities Report

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "optytab"
Given user is on "OpportunitiesPage"
Then user click on "optystucklink"
Given user is on "OptyStuckReportPage"
Then verify the name "optystuckpageheader" "Stuck Opportunities"


Scenario:
TC19_Test Quarterly Summary Report

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "optytab"
Given user is on "OpportunitiesPage"
Then user select dropdown value "drpdwninterval" "current"
Then user select dropdown value "drpdwninclude" "closed"
Then user click on "runreport"
Given user is on "OptyQuerterReportPage"
Then verify the name "headeroptyreportname" "Opportunity Report"











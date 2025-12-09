Feature:
Create Account Test Cases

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
TC10_Create Account

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "accountstab"
Given user is on "CreateAccountPage"
Then user click on "createnewacc"
When user enter into textbox "accountname" "Priyanka RAY"
Then user select dropdown value "drpdwntype" "Technology Partner"
Then user select dropdown value "custpriority" "High"
Then user click on "savebtn"
Then verify the name "verifyaccname" "Priyanka RAY"

Scenario:
TC11_Create new View

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "accountstab"
Given user is on "CreateAccountPage"
Then user click on "createnewview"
Given user is on "AccountNewViewPage"
When user enter into textbox "viewname" "Priyanka RAY"
When user enter into textbox "viewuniqname" "dgr411"
Then user click on "savebtn"
Then verify the Account name "verifyfname" "Priyanka RAY"


Scenario:
TC12_Create new View Edit view

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "accountstab"
Given user is on "CreateAccountPage"
Then user select dropdown value "ViewDropdown" "00BdL00000u5TcD"
Then user click on "EditBtn"
Given user is on "AccountEditViewPage"
When user enter into textbox "EditNewViewName" "Priyanka CCC"
Then user select dropdown value "FilterAccountDropdown" "ACCOUNT.NAME"
Then user select dropdown value "FilterOperatorDropdown" "c"
When user enter into textbox "FilterValueInput" "a"
Then user click on "SaveBtn"
Then verify the Account name "verifyfname" "Priyanka CCC"


Scenario:
TC13_Merge Account

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "accountstab"
Given user is on "CreateAccountPage"
Then user click on "MergeAccountsLink"
Given user is on "MergeAccountPage"
When user enter into textbox "FindAccTextbox" "Priyanka RAY"
Then user click on "FindAccBtn"
Then user click on checkbox "Checkbox1"
Then user click on checkbox "Checkbox2"
Then user click on checkbox "Checkbox3"
Then user click on "NextMergeBtn"
Then user click on "MergeBtn"
Then user accepts the alert
Then verify the name "verifymergeacc" "Priyanka RAY"


Scenario:
TC14_Create account Report

Given user is on "HomePage"
Then user click on "plusicon"
Then user click on "accountstab"
Given user is on "CreateAccountPage"
Then user click on "Report30Days"
Given user is on "AccountReportPage"
Then user click on "DateDropdown"
Then user click on "CreatedDateOption"
Then user click on "FromDateIcon"
Then user click on "FromDateTodayBtn"
Then user click on "SaveReportBtn"
When user enter into textbox "ReportNameInput" "PR413"
When user enter into textbox "UniqueNameInput" "zjh413"
Then wait for 5 sec
Then user click on "SaveAndRunBtn"
Then user click on "CloseDialog"
Then verify the name "verifyreportheader" "PR413"



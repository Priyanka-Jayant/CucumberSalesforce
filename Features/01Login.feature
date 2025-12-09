Feature: Login Test Cases

Scenario:
TC01_Login with valid username and clear password 

Given user launch the application
Given user is on "LoginPage"
When user enter into textbox "username" "username"
And user leaves the password fields empty
Then user click on login Button "login"
Then verify the error message "errormsg" "Error: Please enter your password."


Scenario:
TC02_Login with valid username and valid password 

Given user launch the application
Given user is on "LoginPage"
When user enter into textbox "username" "username"
And user enter into textbox "password" "password"
Then user click on login Button "login"
Then user wait for 20 seconds
And user click on verify button "verifyButton"
Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"


Scenario:
TC03_Check Remember Me

Given user launch the application
Given user is on "LoginPage"
When user enter into textbox "username" "username"
Then check on checkbox "checkremberme"
And user enter into textbox "password" "password"
Then user click on login Button "login"
Then user wait for 20 seconds
And user click on verify button "verifyButton"
Then user is on "HomePage"
And click on usermenu "usermenu"
And click on logout "logout" 
Then user is on "LoginPage"
Then verify the username from textbox "savedusername" "priyankaraysadtechie619@agentforce.com"
And verify check on rememberme "remembermeagain"


Scenario:
TC04A_Forgot password

Given user launch the application
Given user is on "LoginPage"
When user enter into textbox "username" "username"
Then click on the forgot password "forgotpwdlink"
And verify forgot password page displayed "forgotpwdpagetxtbox"


Scenario:
TC04B_Forgot password Error message

Given user launch the application
Given user is on "LoginPage"
When user enter into textbox "username" "122331"
When user enter into textbox "password" "132"
Then user click on login Button "login"
Then verify the error message "errormsg" "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator."

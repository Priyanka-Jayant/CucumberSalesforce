Feature: Test Cases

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
TC05_Select usermenu dropdown

Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
When user click on "usermenu"
#Then verify dropdown list "usermenu" "userMenuItems"
#Then wait for 3 sec
#Then user menu verify dropdown list "UserMenuOptions"
#|  My Profile                      |
#|  My Settings                     |
#|  Developer Console               |
#|  Switch to Lightning Experience  |
#|  Logout                          |


Scenario: 
TC06_My Profile edit lastname

Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
And user click on "usermenu"
When click on "MyProfilePage"
Given user is on "MyProfilePage"
When user click on "Editcontact"
Then user switch to the frame "contactIframe"
When user click on "aboutTab"
When user enter into textbox "lastName" "J"
When user click on "saveAllButton"
And user switch to default content
Then verify the name "updatedlastname" "Priyanka J "


#Given user is on "HomePage"
#Then verify the home tab selected "title" "Priyanka J"
#And click on usermenu "usermenu"
#When click on "MyProfilePage"
#Given user is on "MyProfilePage"
When user click on "postlink"
Then user switch to the frame "postiframe"
When user enter into textbox "texttopost" "Hello Priya!!"
And user switch to default content
When user click on "share"
Then verify the uploaded "verifypost" "Hello Priya!!"


#Given user is on "HomePage"
#Then verify the home tab selected "title" "Priyanka J"
#And click on usermenu "usermenu"
#When click on "MyProfilePage"
#Given user is on "MyProfilePage"
Then wait for 2 sec
When user click on "Filelink"
When user click on "uploadfile"
When user enter the file path "chossefile" "textfile.txt"
When user click on "share"
Then verify the uploaded "uploadSuccessMessage" "textfile"


#Given user is on "HomePage"
#Then verify the home tab selected "title" "Priyanka J"
#And click on usermenu "usermenu"
#When click on "MyProfilePage"
#Given user is on "MyProfilePage"
Then wait for 2 sec
When user hover on "profilePhoto"
When user click on photo "addPhotoLink"
Then user switch to the frame "photoIframe"
When user enter the file path "choosePhoto" "photo.jpg"
Then wait for 3 sec
When user click on "saveBtn"
Then wait for 3 sec
And user crop the profile photo
When user click on "cropSaveBtn"
And user switch to default content



Scenario:
TC07_My Setting

Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
And click on usermenu "usermenu"
When click on the my profile "Mysetting"
Given user is on "MysettingPage"
When user click on "Personalink" 
When user click on "LoginHistoryLink"
And user click on "downloadhistory"
And user click on "DisplayLayoutLink"
And user click on "CustomizeTabsLink"
Then user select dropdown value "AppDropdown" "02udL00000OEJzr"
Then user select dropdown value "TabDropdown" "report"
And user click on "ArrowBtn"
And user click on "SaveBtn"
Then user click on "EmailSetupLink"
Then user click on "EmailSettingsLink"
When user enter into textbox "SenderName" "Priyanka J"
When user enter into textbox "SenderEmail" "Priyakaraysadtechie@gmail.com"
Then user click on "AutoBcc"
Then user click on "EmailSaveBtn"
Then user click on "CalendarLink"
Then user click on "RemindersLink"
Then user click on "TestReminderBtn"
Then verify popup "Reminder"


Scenario:
TC08_Developer Console

Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
And click on usermenu "usermenu"
When user click on "Developerconsole"
Then verify popup "Developer"


Scenario:
TC09_Logout

Given user is on "HomePage"
Then verify the home tab selected "title" "Priyanka J"
And click on usermenu "usermenu"
When user click on "logout"
Then verify login page 




































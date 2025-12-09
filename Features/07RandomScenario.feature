Feature: Random Scenario Test Cases

Background: 
Login without Credentials
Given user launch the application without Credentials by this url

Scenario:
TC33_Verify if the firstname and lastname of the loggedin user is displayed

Given user is on "HomePage"
And get homepage username from "fullnamelink"
When user click on "fullnamelink"
Then user is on "MyProfilePage"
And verify profile username matches stored homepage username "profileUserName"


Scenario:
TC34_Verify the edited lastname is updated at various places

Given user is on "HomePage"
When user click on "fullnamelink"
Then user is on "MyProfilePage"
When user click on "Editcontact"
Then user switch to the frame "contactIframe"
When user click on "aboutTab"
When user enter into textbox "lastName" "J"
When user click on "saveAllButton"
And user switch to default content
Then verify the name "updatedlastname" "Priyanka J "

Scenario:
TC35_Verify the tab customization

Given user is on "HomePage"
Then user click on "plusicon"
When user click on "customizebtn"
Given user is on "CustomizationTabPage"
Then user select dropdown value "selectedTabs" "report"
Then user click on "downArrowBtn"
When user click on "saveBtn"
Given user is on "HomePage"
Then user verify the tab "verifyRemoveTab" is removed

Scenario:
TC36_Blocking an event in the calender

Given user is on "HomePage"
Then user click on "homedatelink"
Given user is on "CalenderPage"
Then verify the name "verifyHeaderName" "Calendar for Priyanka J - Day View"
Then user click on "selectTime"
Then user click on "subCombo"
When user selects value from subject combo window "comboBox"
Then user verifies "verifysubjecttxtbox" contains "Other"
Then user click on "txtboxTimePicker"
When user selects time "dropDownTimePicker" "timePickerOptions" "10:00 PM"
Then user verifies "txtboxTimePicker" contains "10:00 PM"
Then user click on "saveBtn"
Given user is on "CalenderPage"
Then verify the name "verifyHeaderName" "Calendar for Priyanka J - Day View"
And user verify the link "events" is clickable with expected name "Other"


Scenario:
TC37_Blocking an event in the calender with weekly recurrance

Given user is on "HomePage"
Then user click on "homedatelink"
Given user is on "CalenderPage"
Then verify the name "verifyHeaderName" "Calendar for Priyanka J - Day View"
Then user click on "selectTimeForRecurrence"
Then user click on "subCombo"
When user selects value from subject combo window "comboBox"
Then user verifies "verifysubjecttxtbox" contains "Other"
Then user click on "txtboxTimePicker"
When user selects time "dropDownTimePicker" "timePickerOptions" "7:00 PM"
Then user verifies "txtboxTimePicker" contains "7:00 PM"
Then check on checkbox "checkboxRecurrence"
Then user click on "weeklyRadioBtn"
Then check on checkbox "selectWeekday"
When user selects date 2 weeks from today in field "endDateField"
Then user click on "saveBtn"
Given user is on "CalenderPage"
Then verify the name "verifyHeaderName" "Calendar for Priyanka J - Day View"
And user verify the link "events" is clickable with expected name "Other"
Then user click on "monthViewBtn"
Given user is on "MonthviewPage"
Then verify the name "verifyHeaderName" "Calendar for Priyanka J - Month View"
And user verify the link "calendarEvent" is clickable with expected name "Other"











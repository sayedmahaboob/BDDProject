Feature: To validate login functionality
@wip401

Scenario: To validate login using valid credentials


Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user enters text "sayed1991" in textbox using xpath "//input[@name='username']"
And user enters text "sayed1989" in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']"
Then user verifies title to be "Adactin.com - Search Hotel"
Feature: To validate login functionality
Background: using prerequiste details
Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"



Scenario: To validate login using valid username valid password credentials
When user enters text "sayed1991" in textbox using xpath "//input[@name='username']"
And user enters text "sayed1989" in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']"
Then user verifies title to be "Adactin.com - Search Hotel"

Scenario: To validate login using valid username invalid password credentials
When user enters text "sayed1991" in textbox using xpath "//input[@name='username']"
And user enters text "sayed1956" in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']"
Then user verifies title to be "Adactin.com - Hotel Reservation System"

Scenario: To validate login using invalid username valid password credentials
When user enters text "sayedxyz" in textbox using xpath "//input[@name='username']"
And user enters text "sayed1989" in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']"
Then user verifies title to be "Adactin.com - Hotel Reservation System"

Scenario: To validate login using invalid username invalid password credentials
When user enters text "sayedxyz" in textbox using xpath "//input[@name='username']"
And user enters text "sayed5678" in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']"
Then user verifies title to be "Adactin.com - Hotel Reservation System"


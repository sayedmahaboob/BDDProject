Feature: To validate Registration functionality
@wip4013b @regression

Scenario: To validate registration using valid credentials


Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user clicks link using xpath "//a[text()='New User Register Here']"
Then user verifies title to be "Adactin.com - New User Registration"
When user enters details in registration form2
|username|password|repassword|fullname|email| captcha|
| ravi123 | ravi789 | ravi789 | s ravi | ravisunset@gmail.com | india |
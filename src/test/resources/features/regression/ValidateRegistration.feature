Feature: To validate Registration functionality
@wip4012 @regression

Scenario: To validate registration using valid credentials


Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user clicks link using xpath "//a[text()='New User Register Here']"
Then user verifies title to be "Adactin.com - New User Registration"
When user enters text "ravi1989" in textbox using xpath "//input[@name='username']"
And user enters text "ravi1990" in passwordtextbox using xpath "//input[@name='password']"
And user enters text "ravi1990" in passwordtextbox using xpath "//input[@name='re_password']"
And user enters text "s ravi" in textbox using xpath "//input[@name='full_name']"
And user enters text "narang123@gmail.com" in textbox using xpath "//input[@name='email_add']"
And user enters text "india" in textbox using xpath "//input[@name='captcha']"
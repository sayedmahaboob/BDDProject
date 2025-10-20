Feature: To validate login functionality

Scenario Outline:validate login using different creditials



Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user enters text '<username>' in textbox using xpath "//input[@name='username']"
And user enters text '<password>' in passwordtextbox using xpath "//input[@name='password']"
And user clicks button using xpath "//input[@name='login']" 
Then user verifies title to be '<Expt Title>'
Examples:
| username | password | Expt Title |
| sayed1991 | sayed1989 | Adactin.com - Search Hotel |
| sayed1991 | sayed1234| Adactin.com - Hotel Reservation System |
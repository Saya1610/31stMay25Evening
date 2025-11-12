Feature: testing feature
Background:
    Given I am on home page 
    Given I am on login page
@login
Scenario:
TC01:Validate coverfox Health Insurance Plan for single person
#Given I am on home page
When I click on get started button
And I click on next button
And I provide age as "23" and click on next button
And I provide pincode as "416416",mobNumber as "8888888888" and click on continue button
Then matching Health Insurance Plans should be displayed as "48"
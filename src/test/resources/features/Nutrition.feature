Feature: Nutrition Page Functional Tests on Nestlé Site

  Background:
    Given I launch the browser and open the Nestle homepage
    And I accept all cookies on homepage

  Scenario: Validate Nutrition page navigation, sharing, and downloads
    When I click on the Nutrition menu item
    Then I should see the Go to Ask Nestlé popup
    When I click the Go to Ask Nestlé button
    Then I should be redirected to the Ask Nestlé page
    Given I am on the Nutrition page
    When I click the LinkedIn social share icon
    Then a new tab should open with LinkedIn share URL
    When I scroll to the Downloads section
    And I click the Creating Shared Value PDF download link
    Then the PDF file should be downloaded successfully

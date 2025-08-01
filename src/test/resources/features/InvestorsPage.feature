Feature: Investors Page Reports

  Scenario: Validate XLSX download and skip unavailable analytics
    Given I navigate to the Investors publications page
    And I accept cookies if present
    And I download the half-year XLSX report
    Then the file should be downloaded successfully
    And the XLSX file should contain a non-empty first cell

    Given Stock analytics are unavailable
    Then I skip the stock price analytics verification

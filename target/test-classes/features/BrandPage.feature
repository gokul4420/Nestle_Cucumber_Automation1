Feature: Nestlé Brand Page Full Validation

  Background:
    Given I open the Nestlé homepage
    And I accept all cookies

  Scenario: Validate full functionality of the Brands page
    When I navigate to the brands page
    Then the page title should contain "brands"
    And each brand tile should have an image, name, and valid link
    And the category list should be visible and not empty
    And all categories should be clickable links
    When I click the first clickable category
    Then the page should either redirect or filter by category
    And the slider should scroll from start to end
    And the search bar should be visible
    When I enter "kit" in the search bar
    Then the page should not reload and results should filter

Feature: Nestlé Homepage Functional Testing

  Background:
    Given I launch the Nestlé homepage
    And I accept cookies if banner is visible

  Scenario: Validate full homepage functionality
    When I accept cookies
    Then the cookie banner should disappear

    When I click on the region dropdown
    Then the region dropdown should be visible

    Then the original homepage tab should be intact

    When I click the logo
    Then I should be on the homepage

    When I go to the Brands page via menu
    Then I should land on the Brands page
    And I return back to homepage from Brands

    When I click the next arrow on the carousel
    Then the slide should move forward
    When I click the previous arrow
    Then the slide should move back

    When I scroll to the Latest News section
    And I click the More news button
    Then I should be redirected to the News page

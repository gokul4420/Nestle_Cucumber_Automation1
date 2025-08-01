Feature: Media Page Functional Tests on Nestlé Website

  Background:
    Given I am on the Nestle homepage

  @Media
  Scenario: Validate all Media Hub sections
    Then I should see news items sorted by date
    And I should see multimedia captions and metadata
    And I should be on the media contacts page
    And I should see a feedback button on media page

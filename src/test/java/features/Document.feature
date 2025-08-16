Feature: Document Page feature

  @validDocument
  Scenario: Verify Document tab
    Given user logs in successfully
    And user click on Document in side bar
    Then a folders and a notes should be displayed
    When user input new note
    Then Name new note should be display below list note

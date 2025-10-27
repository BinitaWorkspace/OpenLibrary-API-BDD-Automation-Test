Feature: Validate OpenLibrary Author API

  Scenario: Verify author details for OL1A
    Given I send a GET request to "https://openlibrary.org/authors/OL1A.json"
    Then the response should contain "personal_name" as "Sachi Rautroy"
    And the response should contain "alternate_names" with value "Yugashrashta Sachi Routray"

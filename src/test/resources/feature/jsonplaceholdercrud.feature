Feature: Json Placeholder post Application

  As a user i want to test Json Placeholder post Application

  Scenario : Verify CRUD operation of Json Placeholder products application
    Given Json Placeholder post application is running
    When I create post with title body and userId
    And I update the post with title body and userId
    And I patching record with title
    And I delete the record
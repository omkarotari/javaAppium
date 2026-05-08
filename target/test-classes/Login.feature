@test
Feature: Login scenarios



  Scenario Outline: Login with invalid user name
    When I enter user name as "<userName>"
    And I enter password as "<password>"
    And I login
    Then login should fail with an error "<err>"
    Examples:
      | userName        | password     | err                                                       |
      | invalidUserName | secret_sauce | Username and password do not match any user in this service. |

  Scenario: Login with fingerprint
    When user clicks biometric button
    And user touches finger
    Then Then I should see Product page with title "PRODUCTS"

#
#  Scenario Outline: Login with invalid password
#    When I enter user name as "<userName>"
#    And I enter password as "<password>"
#    And I login
#    Then login should fail with an error "<err>"
#    Examples:
#      | userName      | password        | err                                                       |
#      | standard_user | invalidPassword | Username and password do not match any user in this service. |
#
#  Scenario Outline: Login with valid username and  password
#    When I enter user name as "<userName>"
#    And I enter password as "<password>"
#    And I login
#    Then I should see Product page with title "<title>"
#    Examples:
#      | userName      | password     | title    |
#      | standard_user | secret_sauce | PRODUCTS |
@tag
Feature: Errorvalidation

  

  @tag2
  Scenario Outline: Error validation testing 
    Given I landed on Ecommerce Page
    Given Logged in with Username <name> and password <password>
   
    Then ErrorConfirmation is displayed

    Examples:
      | name                    | password    
      | sinharishav71@gmail.com | PRODOsTtt@1234 
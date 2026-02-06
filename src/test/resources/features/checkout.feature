Feature: Checkout Product till Payment Page

  Scenario Outline: Successful checkout till payment page
    Given User launches the OpenCart application
    Then Verify the opencart application homepage
    When Scroll upto products in the homepage
    When Select the product in the homepage
    When Verify productname in the product page
    When add the product to the cart in the product page
    Then Verify product is added to the cart
    When Click on the cart button in the product page

    
    
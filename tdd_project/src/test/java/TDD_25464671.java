import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cs4004tdd25464671.BankAccountManagementSystem_25464671;

public class TDD_25464671 {
    private BankAccountManagementSystem_25464671 bank;
    
    
    @BeforeEach
    void setup() {
        bank = new BankAccountManagementSystem_25464671();
    }
    
    /** 
     * Test 1:
     * TR-Constructor-1 and TR-BalanceInquiry-2
    */
    @Test 
    void BankAccountManagmentSystem_25464671InitialisedNoAccountsCreatedGetBalanceReturnsMinusOne(){
        BankAccountManagementSystem_25464671 myBank = new BankAccountManagementSystem_25464671();
        Assertions.assertEquals(-1, myBank.getBalance("12345678"));
    }
    
    /**
     * Test 2:
     * TR-AccountCreation-1 (with TR-BalanceInquiry-1)
     */
    @Test 
    void newAccountCreatedCreateAccountReturnsTrueAndGetBalanceReturnsInitialBalance(){
        Assertions.assertTrue(bank.createAccount("87654321", 100));
        Assertions.assertEquals(100, bank.getBalance("87654321"));
    }
    
    /**
     * Test 3: 
     * TR-AccountCreation-2, TR-AccountCreation-3
     * Zero balance should return false
     * Negative Balance should return false
     * No account exists	
     */
     @Test
     void onAccountCreationWithInitialBalanceZeroOrNegativeReturnFalseAndNoAccountCreated(){
         Assertions.assertFalse(bank.createAccount("123",0));
         Assertions.assertFalse(bank.createAccount("321", -5));
         Assertions.assertEquals(-1, bank.getBalance("123"));
         Assertions.assertEquals(-1, bank.getBalance("321"));
     }
     
     /**
      * Test 4:
      * TR-AccountCreation-4
      * Account creation with duplicate accountId returns false
      * Accout's balance does not change
      */
      @Test
      void onAccountCreationWithDuplicateIdReturnsFalseAndBalandDoesNotChange(){
          bank.createAccount("111",50);
          Assertions.assertFalse(bank.createAccount("111", 100));
          Assertions.assertEquals(100, bank.getBalance("111"));
      }
}

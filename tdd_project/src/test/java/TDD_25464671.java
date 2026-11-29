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
          Assertions.assertEquals(50, bank.getBalance("111"));
      }
      
      /**
      * Test 5:
      * TR-Deposit-1
      * deposit() method should add to account amount specified
      * Returns amount
      * Balance is increased
      * 
      * TR-Deposit-2
      * Non-existing account returns -1
      * 
      * TR-Deposit-3
      * Zero amount returns 0
      * Balance does not change
      * 
      * TR-Deposit-4
      * Negative amount returns -2
      * Balance does not change
      */
      @Test
      void onDepositOkReturnsAmountNonExistingAccountReturnsMinusOneZeroAmmountReturnsZeroNegativeAmountReturnsMinusTwo(){
          bank.createAccount("123", 100);
          double res = bank.deposit("123", 20);
          double balance = bank.getBalance("123");
          Assertions.assertEquals(20, res);
          Assertions.assertEquals(120, balance);
          
          double resNonExist = bank.deposit("333", 50);
          Assertions.assertEquals(-1, resNonExist);
          
          double resZero = bank.deposit("123",0);
          double balanceZero = bank.getBalance("123");
          Assertions.assertEquals(0, resZero);
          Assertions.assertEquals(120, balanceZero);
          
          double resNegative = bank.deposit("123",-10);
          double balanceNegative = bank.getBalance("123");
          Assertions.assertEquals(-2,resNegative);
          Assertions.assertEquals(120, balanceNegative);
      }
      
       /**
      * Test 6:
      * TR-Withdraw-1
      * withdraw() method should remove from account amount specified
      * Returns amount
      * Balance is increased
      * 
      * TR-Withdraw-2
      * Non-existing account returns -1
      * 
      * TR-Withdraw-3
      * Zero amount returns 0
      * Balance does not change
      * 
      * TR-Withdraw-4
      * Negative amount returns -2
      * Balance does not change
      */
      @Test
      void onWithdrawOkReturnsAmountNonExistingAccountReturnsMinusOneZeroAmmountReturnsZeroNegativeAmountReturnsMinusTwo(){
          bank.createAccount("123", 100);
          double res = bank.withdraw("123", 20);
          double balance = bank.getBalance("123");
          Assertions.assertEquals(20, res);
          Assertions.assertEquals(80, balance);
          
          double resNonExist = bank.withdraw("333", 50);
          Assertions.assertEquals(-1, resNonExist);
          
          double resZero = bank.withdraw("123",0);
          double balanceZero = bank.getBalance("123");
          Assertions.assertEquals(0, resZero);
          Assertions.assertEquals(80, balanceZero);
          
          double resNegative = bank.withdraw("123",-10);
          double balanceNegative = bank.getBalance("123");
          Assertions.assertEquals(-2,resNegative);
          Assertions.assertEquals(80, balanceNegative);
      }
      
    /**
     * Test 7:
     * TR-OverdraftProtection-1
     * Reject withdrawal when an amount is greater then the balance
     * Return -3
     * Balance does not change
     * 
     * TR-OverdraftProtection-3 
     * Allow to withdraw an amount equal to balance
     * Return amount
     * Balance becomes 0
     */
    @Test
    void onWithdrawalAmountExceedsBalanceRejectAndReturnMinusThreeButEqualAmountAllow(){
        bank.createAccount("123",100);
        double resReject = bank.withdraw("123", 200);
        double balance = bank.getBalance("123");
        Assertions.assertEquals(-3, resReject);
        Assertions.assertEquals(100, balance);
        
        bank.createAccount("1234", 100);
        double resOk = bank.withdraw("1234", 100);
        double balanceOk = bank.getBalance("1234");
        Assertions.assertEquals(100, resOk);
        Assertions.assertEquals(0, balanceOk);
    }
    
    /**
     * Test 8
     * TR-OverdraftProtection-2 
     * The balance is never negative
     * At the current implementation negative balances could not be achived 
     */
     @Test
     void accountBalanceIsNeverNegative(){
         bank.createAccount("123",100);
         bank.withdraw("123",101);
         double balance = bank.getBalance("123");
         Assertions.assertTrue(balance >= 0);
         bank.deposit("123",-101);
         balance = bank.getBalance("123");
         Assertions.assertTrue(balance >= 0);         
     }
} 

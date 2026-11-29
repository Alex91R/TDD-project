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
    
    /* TR-Constructor-1 To create an account, we need to initialise the system  
     * TR-AccountCreation-1 Spec 1.1 - Method successfully creates an account 
    */
    @Test 
    void BankAccountManagmentSystem_25464671ConstructorTest(){
        BankAccountManagementSystem_25464671 myBank = new BankAccountManagementSystem_25464671();
        Assertions.assertDoesNotThrow(() -> myBank.createAccount("12345678", 100));
        Assertions.assertEquals(100, myBank.getBalance("12345678"));
    }
    
}

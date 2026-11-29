package cs4004tdd25464671;

import java.util.HashMap;

public class BankAccountManagementSystem_25464671 {
    private HashMap<String, Double> accounts;
    
    public BankAccountManagementSystem_25464671(){
        this.accounts = new HashMap<String, Double>(); 
    }
    
    public boolean createAccount(String accountId, double balance){
        if(accountId == null || accounts.containsKey(accountId)){
            return false;
        }
        if (balance <= 0){
            return false;
        }
        accounts.put(accountId, balance);
        return true;
    }
    
    public double deposit(String accountId, double amount){
        if(accountId == null || !accounts.containsKey(accountId)){
            return -1;
        }
        if(amount == 0){
            return 0;
        }
        if(amount < 0){
            return -2;
        }
        
        double balance = accounts.get(accountId);
        balance += amount;
        accounts.put(accountId, balance);
        
        return amount;
    }
    
    public double withdraw(String accountId, double amount){
        if(accountId == null || !accounts.containsKey(accountId)){
            return -1;
        }
        if(amount == 0){
            return 0;
        }
        if(amount < 0){
            return -2;
        }
        
        double balance = accounts.get(accountId);
        if (amount > balance){
            return -3;
        }
        
        balance -= amount;
        accounts.put(accountId, balance);
        
        return amount;
    }
    
    public double getBalance(String accountId){
        if(accounts.get(accountId) == null){
            return -1.0;
        }
        return accounts.get(accountId);
    }
}
// Problem: Leetcode 2043. Simple Bank System (simple-bank-system)
// https://leetcode.com/problems/simple-bank-system
class Bank {

    long[] balance;

    public Bank(long[] balance) {
        this.balance = balance;
    }
    
    public boolean transfer(int account1, int account2, long money) {
        if (!validAccount(account1) || !validAccount(account2)) {
            return false;
        }
        account1--;
        account2--;
        if (balance[account1] < money) {
            return false;
        }
        balance[account1] -= money;
        balance[account2] += money;
        return true;
    }
    
    public boolean deposit(int account, long money) {
        if (!validAccount(account)) {
            return false;
        }
        account--;
        balance[account] += money;
        return true;
    }
    
    public boolean withdraw(int account, long money) {
        if (!validAccount(account)) {
            return false;
        }
        account--;
        if (balance[account] < money) {
            return false;
        }
        balance[account] -= money;
        return true;
    }

    private boolean validAccount(int account) {
        return account > 0 && account <= balance.length;
    }
}

/**
 * Your Bank object will be instantiated and called as such:
 * Bank obj = new Bank(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */
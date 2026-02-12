import java.time.LocalDateTime;

public class BankAccount {
    String ownerName;

    int balance;

    LocalDateTime opening_date;

    boolean blocked;

    BankAccount(String ownerName){
        this.ownerName = ownerName;
        this.balance = 0;
        this.opening_date = LocalDateTime.now();
        this.blocked = false;
    }

    boolean deposit(int amount){
        if(blocked){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        balance += amount;
        return true;
    }

    boolean withdraw(int amount){
        if(blocked){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        if(amount > balance){
            return false;
        }
        balance -= amount;
        return true;
    }

    boolean transfer(BankAccount otherAccount, int amount){
        if(this.blocked || otherAccount.blocked){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        if(amount > this.balance){
            return false;
        }
        this.balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpening_date() {
        return opening_date;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}


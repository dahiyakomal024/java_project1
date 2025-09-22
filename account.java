import java.util.Scanner;

public class account {
    int accountNumber;
    String accountHolderName;
    double balance;
    String email;
    String phoneNumber;

    account(int accountNumber, String accountHolderName, double balance, String email, String phoneNumber) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient funds for withdrawal.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    public void updateContactInfo(String newEmail, String newPhoneNumber) {
        if (newEmail != null && newEmail.contains("@")) {
            this.email = newEmail;
        } else{
            System.out.println("Invalid email address.");
        }
        if( newPhoneNumber != null && newPhoneNumber.matches("\\d{10}")) {
            this.phoneNumber = newPhoneNumber;
        } else {
            System.out.println("Invalid phone number. It should be 10 digits.");
        }
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
    }
    
}


class UserInterface {
    private account[] accounts;
    private int accountCount;
    private int nextAccountNumber;
    private Scanner scanner;

    
    public UserInterface() {
        accounts = new account[5];       
        accountCount = 0;
        nextAccountNumber = 1001;
        scanner = new Scanner(System.in);
    }

    private void ensureCapacity() {
        if (accountCount >= accounts.length) {
            account[] tmp = new account[accounts.length * 2];
            for (int i = 0; i < accounts.length; i++){
                tmp[i] = accounts[i];
            }
            accounts = tmp;
        }
    }

    private int findIndexByAccountNumber(int accNo) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accountNumber == accNo) return i;
        }
        return -1;
    }

    private int safeReadInt(String prompt) {
        System.out.print(prompt);
        try {
            String s = scanner.nextLine().trim();
            return Integer.parseInt(s);
        } catch (Exception e) {
            System.out.println("Invalid integer input.");
            return Integer.MIN_VALUE;
        }
    }

    private double safeReadDouble(String prompt) {
        System.out.print(prompt);
        try {
            String s = scanner.nextLine().trim();
            return Double.parseDouble(s);
        } catch (Exception e) {
            System.out.println("Invalid number input.");
            return Double.NaN;
        }
    }


    public void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { 
            System.out.println("Name cannot be empty."); 
            return; 
        }

        double init = safeReadDouble("Enter initial deposit: ");
        if (Double.isNaN(init) || init < 0) { 
            System.out.println("Invalid deposit."); 
            return; 
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter phone (digits only): ");
        String phone = scanner.nextLine().trim();

        ensureCapacity();
        accounts[accountCount++] = new account(nextAccountNumber, name, init, email, phone);
        System.out.println("Account created. Account Number: " + nextAccountNumber);
        nextAccountNumber++;
    }

    // performDeposit(): deposit into chosen account
    public void performDeposit() {
        int accNo = safeReadInt("Enter account number: ");
        if (accNo == Integer.MIN_VALUE) return;
        int idx = findIndexByAccountNumber(accNo);

        if (idx == -1) { 
            System.out.println("Account not found.");
            return;
        }

        double amt = safeReadDouble("Enter amount to deposit: ");
        if (Double.isNaN(amt)) return;
        accounts[idx].deposit(amt);
    }

    public void performWithdrawal() {
        int accNo = safeReadInt("Enter account number: ");
        if (accNo == Integer.MIN_VALUE) return;
        int idx = findIndexByAccountNumber(accNo);
        if (idx == -1) { System.out.println("Account not found."); return; }

        double amt = safeReadDouble("Enter amount to withdraw: ");
        if (Double.isNaN(amt)) return;
        accounts[idx].withdraw(amt);
    }

    public void showAccountDetails() {
        int accNo = safeReadInt("Enter account number: ");
        if (accNo == Integer.MIN_VALUE) return;
        int idx = findIndexByAccountNumber(accNo);
        if (idx == -1) { System.out.println("Account not found."); return; }

        accounts[idx].displayAccountInfo();
    }

    public void updateContact() {
        int accNo = safeReadInt("Enter account number: ");
        if (accNo == Integer.MIN_VALUE) return;
        int idx = findIndexByAccountNumber(accNo);
        if (idx == -1) { System.out.println("Account not found."); return; }

        System.out.print("New email (or press Enter to skip): ");
        String email = scanner.nextLine().trim();
        System.out.print("New phone (or press Enter to skip): ");
        String phone = scanner.nextLine().trim();

       
        String useEmail = email.isEmpty() ? accounts[idx].email : email;
        String usePhone = phone.isEmpty() ? accounts[idx].phoneNumber : phone;

        accounts[idx].updateContactInfo(useEmail, usePhone);
    }

    public void mainMenu() {
        while (true) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show account details");
            System.out.println("5. Update contact");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": createAccount(); break;
                case "2": performDeposit(); break;
                case "3": performWithdrawal(); break;
                case "4": showAccountDetails(); break;
                case "5": updateContact(); break;
                case "6": System.out.println("Exiting..."); return;
                default: System.out.println("Pick 1-6.");
            }
        }
    }

    public static void main(String[] args) {
        UserInterface obj = new UserInterface();
        obj.mainMenu();
    }
}
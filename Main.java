import java.util.Scanner;
abstract class Account {
    long Accnumber;
    String name;
    String Branch_name;
    String IFSC;
    long phnum;
    double balance;
    Account(long Accnumber, String name, String Branch_name, String IFSC, long phnum, double balance) {
        this.Accnumber = Accnumber;
        this.name = name;
        this.Branch_name = Branch_name;
        this.IFSC = IFSC;
        this.phnum = phnum;
        this.balance = balance;
    }
    abstract void deposit(double amt);
    abstract void withdraw(double amt);
    abstract void transfer(Account acc, double amt);
}
class BANK extends Account {
    BANK(long Accnumber, String name, String Branch_name, String IFSC, long phnum, double balance) {
        super(Accnumber, name, Branch_name, IFSC, phnum, balance);
    }
    @Override
    public void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited amount: " + amt);
        System.out.println("Balance: " + balance);
    }
    @Override
    public void withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            System.out.println("Withdrawn amount: " + amt);
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    @Override
    public void transfer(Account acc, double amt) {
        if (amt <= balance) {
            balance -= amt;
            acc.balance += amt;
            System.out.println("Transferred " + amt + " to Account: " + acc.Accnumber);
            System.out.println("Your Balance: " + balance);
        } else {
            System.out.println("Insufficient balance for transfer!");
        }
    }
}
class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BANK b1 = new BANK(363935, "Ram", "SBI", "SBIN900316", 9786556, 5500.45);
        BANK b2 = new BANK(987654, "Shyam", "HDFC", "HDFC000123", 9876543, 3000.00);
        boolean  ans = true;
        while (ans) {
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    double dep = sc.nextDouble();
                    b1.deposit(dep);
                    break;
                case 2:
                    double wit = sc.nextDouble();
                    b1.withdraw(wit);
                    break;
                case 3:
                    //double trans = sc.nextDouble();
                    System.out.println("\n--- Account Transferred Details ---");
                    System.out.println("Account Number: " + b2.Accnumber);
                    System.out.println("Name: " + b2.name);
                    System.out.println("Branch: " + b2.Branch_name);
                    System.out.println("IFSC: " + b2.IFSC);
                    System.out.println("Phone: " + b2.phnum);
                    System.out.println("Balance: " + b2.balance);
                    
                    break;
                case 4:
                    System.out.println("\n--- Account 1 Details ---");
                    System.out.println("Account Number: " + b1.Accnumber);
                    System.out.println("Name: " + b1.name);
                    System.out.println("Branch: " + b1.Branch_name);
                    System.out.println("IFSC: " + b1.IFSC);
                    System.out.println("Phone: " + b1.phnum);
                    System.out.println("Balance: " + b1.balance);
                    break;
                case 5:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    ans = false;
                    break;
            }
        }
    }
}
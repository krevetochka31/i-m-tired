public class Customer {
    private String nameofcust;
    private int age;
    private boolean debt;
    private int balance;

    public Customer() {
    }
    public Customer(String nameofcust, int age, boolean debt, int balance) {
        this.nameofcust = nameofcust;
        setAge(age);
        this.balance=balance;
        this.debt=debt;
    }

    public String getNameofcust() {return nameofcust;}
    public void setNameofcust(String nameofcust) {this.nameofcust = nameofcust;}

    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}

    public int getBalance() {return balance;}
    public void setBalance(int balance) {this.balance = balance;}

    public boolean hasDebt() {return debt;}
    public void setDebt(boolean debt) {this.debt = debt;}

    //methods
    public boolean canBorrow() {
        if (debt) return false;
        else return true;
    }
    public void fine(int amountoffine) {
        if(amountoffine>balance) System.out.println("Not enough money to pay debt");
        else {
            balance=balance-amountoffine;
            System.out.println("Fine is paid");
        }
    }
}
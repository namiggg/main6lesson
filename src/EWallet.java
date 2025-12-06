public class EWallet {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        if(amount<0){
            System.out.println("homretli musteri, medaxil menfi olmamalidir !");
            return;
        }
        balance+=amount;
    }
    public void withdraw(double amount){
        if(balance<amount){
            System.out.println("hormetli musteri, balansinizda kifayet qeder vesait yoxdur.");
            return;
        }
        else if(amount<0){
            System.out.println("homretli musteri, mexaric menfi olmamalidir !");
            return;
        }
        balance-=amount;

    }
}

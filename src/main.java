import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        EWallet wallet = new EWallet();
        Scanner sc = new Scanner(System.in);

        System.out.println("seciminiz edin : \n1.medaxil\n2.mexaric");
        int secim = sc.nextInt();
        switch (secim){
            case 1:
                System.out.println("medaxil meblegini daxil edin:");
                double deyer = sc.nextDouble();
                wallet.deposit(deyer);
                System.out.println("cari balans -> "+wallet.getBalance());
                break;
            case 2:
                System.out.println("mexaric meblegini daxil edin:");
                double deyer1 = sc.nextDouble();
                wallet.withdraw(deyer1);
                System.out.println("cari balans -> "+wallet.getBalance());
                break;
        }
    }
}

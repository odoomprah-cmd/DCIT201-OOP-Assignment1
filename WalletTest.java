public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Daniel", "0543456789", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Prah", "0507654321", "5678");

        // Test deposit
        System.out.println(wallet1.deposit(2000.0)); // true
        System.out.println(wallet1.getBalance()); // 2000.0
        System.out.println(wallet1.deposit(-500.0)); // false


        // Test withdraw
        System.out.println(wallet1.withdraw(50.0, "1234")); // true
        System.out.println(wallet1.getBalance()); // 1950.0

        // Test transfer
        System.out.println(wallet1.transfer(wallet2, 30.0, "1234")); // true
        System.out.println(wallet1.getBalance()); // 1920.0
        System.out.println(wallet2.getBalance()); // 30.0

        // Test change PIN
        System.out.println(wallet1.changePin("1234", "4321")); // true
        System.out.println(wallet1.withdraw(10.0, "4321")); // true

        // Withdraw using wrong PIN
        System.out.println(wallet1.withdraw(10.0, "1234")); // false

        // Withdraw exceeding available balance
        System.out.println(wallet1.withdraw(2000.0, "4321")); // false

        // Withdraw exceeding daily limit
        System.out.println(wallet1.deposit(4000.0)); // true
        System.out.println(wallet1.withdraw(5010.0, "4321")); // false

        // Invalid number using trycatch block
        try {
            new MoMoWallet("John", "123456789", "0000");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Invalid phone number format
        }

           //printing both wallet objects by toString method
            System.out.println(wallet1);
            System.out.println(wallet2); 
    }
}

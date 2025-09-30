public class AkunBankTest {
    public static void main(String[] args) {
        AkunBank brimo = new AkunBank(1000000);
        System.out.println(brimo.showSaldo());

        // System.out.println(brimo.saldo); // error, saldo bersifat private
    }
}

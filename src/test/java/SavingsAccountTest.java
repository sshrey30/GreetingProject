import org.example.SavingsAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
    @Test
    public void testWithdraw() {
        System.out.println("Testing withdraw...");
        double openingBalance = 1000;
        double amtToWithdraw = 200;
        SavingsAccount acc = new SavingsAccount(openingBalance);
        Assertions.assertTrue(acc != null);
        System.out.println("Object creation test case passed...");
        acc.withdraw(amtToWithdraw);
        double expectedBalance = openingBalance - amtToWithdraw;
        Assertions.assertEquals(expectedBalance, acc.showBalance());
        System.out.println("Withdraw testcase passed...");
        System.out.println("Tested withdraw...");
    }
}

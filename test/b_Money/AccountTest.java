package b_Money;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {
	Currency SEK, DKK;
	Bank Nordea;
	Bank DanskeBank;
	Bank SweBank;
	Account testAccount;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		SweBank.openAccount("Alice");
		testAccount = new Account("Hans", SEK);
		testAccount.deposit(new Money(10000000, SEK));

		SweBank.deposit("Alice", new Money(1000000, SEK));
	}
	
	@Test
	public void testAddRemoveTimedPayment() {
		/* timedPaymentExists reflects add/remove; add is done via Bank in real use. */
		testAccount.addTimedPayment("tp1", 1, 1, new Money(100, SEK), SweBank, "Alice");
		assertTrue(testAccount.timedPaymentExists("tp1"));
		testAccount.removeTimedPayment("tp1");
		assertFalse(testAccount.timedPaymentExists("tp1"));
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		/* Timed payment triggers after next ticks; balance decreases at source, increases at target. */
		testAccount.addTimedPayment("pay1", 2, 1, new Money(100000, SEK), SweBank, "Alice");
		assertEquals(Integer.valueOf(10000000), testAccount.getBalance().getAmount());
		testAccount.tick();
		assertEquals(Integer.valueOf(9900000), testAccount.getBalance().getAmount());
		assertEquals(Integer.valueOf(1010000), SweBank.getBalance("Alice"));
		testAccount.tick();
		testAccount.tick();
		assertEquals(Integer.valueOf(9600000), testAccount.getBalance().getAmount());
		assertEquals(Integer.valueOf(1300000), SweBank.getBalance("Alice"));
	}

	@Test
	public void testAddWithdraw() {
		/* deposit increases balance, withdraw decreases it. */
		Account acc = new Account("Test", SEK);
		acc.deposit(new Money(50000, SEK));
		assertEquals(Integer.valueOf(50000), acc.getBalance().getAmount());
		acc.withdraw(new Money(20000, SEK));
		assertEquals(Integer.valueOf(30000), acc.getBalance().getAmount());
	}
	
	@Test
	public void testGetBalance() {
		/* getBalance returns current content; setUp deposited 10000000 (100000.00 SEK). */
		assertEquals(Integer.valueOf(10000000), testAccount.getBalance().getAmount());
		assertSame(SEK, testAccount.getBalance().getCurrency());
	}
}

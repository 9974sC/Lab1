package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BankTest {
	Currency SEK, DKK;
	Bank SweBank, Nordea, DanskeBank;
	
	@Before
	public void setUp() throws Exception {
		DKK = new Currency("DKK", 0.20);
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		Nordea = new Bank("Nordea", SEK);
		DanskeBank = new Bank("DanskeBank", DKK);
		SweBank.openAccount("Ulrika");
		SweBank.openAccount("Bob");
		Nordea.openAccount("Bob");
		DanskeBank.openAccount("Gertrud");
	}

	@Test
	public void testGetName() {
		/* getName must return the bank name set in constructor. */
		assertEquals("SweBank", SweBank.getName());
		assertEquals("Nordea", Nordea.getName());
		assertEquals("DanskeBank", DanskeBank.getName());
	}

	@Test
	public void testGetCurrency() {
		/* getCurrency must return the base currency of the bank. */
		assertSame(SEK, SweBank.getCurrency());
		assertSame(SEK, Nordea.getCurrency());
		assertSame(DKK, DanskeBank.getCurrency());
	}

	@Test(expected = AccountExistsException.class)
	public void testOpenAccount() throws AccountExistsException, AccountDoesNotExistException {
		/* Opening an existing account must throw AccountExistsException. */
		SweBank.openAccount("Ulrika");
	}

	@Test
	public void testDeposit() throws AccountDoesNotExistException {
		/* Deposit must increase balance; getBalance verifies. */
		SweBank.deposit("Ulrika", new Money(50000, SEK));
		assertEquals(Integer.valueOf(50000), SweBank.getBalance("Ulrika"));
		SweBank.deposit("Ulrika", new Money(25000, SEK));
		assertEquals(Integer.valueOf(75000), SweBank.getBalance("Ulrika"));
	}

	@Test(expected = AccountDoesNotExistException.class)
	public void testDepositInvalidAccount() throws AccountDoesNotExistException {
		/* Deposit to non-existent account must throw. */
		SweBank.deposit("NonExistent", new Money(100, SEK));
	}

	@Test
	public void testWithdraw() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(100000, SEK));
		SweBank.withdraw("Bob", new Money(30000, SEK));
		assertEquals(Integer.valueOf(70000), SweBank.getBalance("Bob"));
	}

	@Test(expected = AccountDoesNotExistException.class)
	public void testWithdrawInvalidAccount() throws AccountDoesNotExistException {
		SweBank.withdraw("NonExistent", new Money(100, SEK));
	}
	
	@Test
	public void testGetBalance() throws AccountDoesNotExistException {
		/* New accounts start at 0. After deposit, balance matches. */
		assertEquals(Integer.valueOf(0), SweBank.getBalance("Ulrika"));
		SweBank.deposit("Ulrika", new Money(10000, SEK));
		assertEquals(Integer.valueOf(10000), SweBank.getBalance("Ulrika"));
	}

	@Test(expected = AccountDoesNotExistException.class)
	public void testGetBalanceInvalidAccount() throws AccountDoesNotExistException {
		SweBank.getBalance("NonExistent");
	}
	
	@Test
	public void testTransfer() throws AccountDoesNotExistException {
		SweBank.deposit("Ulrika", new Money(100000, SEK));
		SweBank.transfer("Ulrika", "Bob", new Money(40000, SEK));
		assertEquals(Integer.valueOf(60000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(40000), SweBank.getBalance("Bob"));
		/* Cross-bank transfer. */
		SweBank.deposit("Ulrika", new Money(50000, SEK));
		SweBank.transfer("Ulrika", DanskeBank, "Gertrud", new Money(20000, SEK));
		assertEquals(Integer.valueOf(90000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(20000), DanskeBank.getBalance("Gertrud"));
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		/* Add timed payment: Ulrika pays Bob every 2 ticks, first payment in 1 tick. */
		SweBank.deposit("Ulrika", new Money(100000, SEK));
		SweBank.addTimedPayment("Ulrika", "pay1", 2, 1, new Money(10000, SEK), SweBank, "Bob");
		assertEquals(Integer.valueOf(100000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(0), SweBank.getBalance("Bob"));
		SweBank.tick();
		assertEquals(Integer.valueOf(90000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(10000), SweBank.getBalance("Bob"));
		SweBank.tick();
		SweBank.tick();
		assertEquals(Integer.valueOf(70000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(30000), SweBank.getBalance("Bob"));
		SweBank.removeTimedPayment("Ulrika", "pay1");
		SweBank.tick();
		SweBank.tick();
		assertEquals(Integer.valueOf(70000), SweBank.getBalance("Ulrika"));
		assertEquals(Integer.valueOf(30000), SweBank.getBalance("Bob"));
	}
}

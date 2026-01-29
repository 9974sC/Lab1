package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class MoneyTest {
	Currency SEK, DKK, NOK, EUR;
	Money SEK100, EUR10, SEK200, EUR20, SEK0, EUR0, SEKn100;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
		SEK100 = new Money(10000, SEK);
		EUR10 = new Money(1000, EUR);
		SEK200 = new Money(20000, SEK);
		EUR20 = new Money(2000, EUR);
		SEK0 = new Money(0, SEK);
		EUR0 = new Money(0, EUR);
		SEKn100 = new Money(-10000, SEK);
	}

	@Test
	public void testGetAmount() {
		/* getAmount must return the integer amount (last two digits = decimals). */
		assertEquals(Integer.valueOf(10000), SEK100.getAmount());
		assertEquals(Integer.valueOf(0), SEK0.getAmount());
		assertEquals(Integer.valueOf(-10000), SEKn100.getAmount());
	}

	@Test
	public void testGetCurrency() {
		/* getCurrency must return the same Currency instance used in the constructor. */
		assertSame(SEK, SEK100.getCurrency());
		assertSame(EUR, EUR10.getCurrency());
	}

	@Test
	public void testToString() {
		/* Format: "whole.frac CURRENCY". 10000 = 100.00 SEK, 1000 EUR = 10.00 EUR. */
		assertEquals("100.00 SEK", SEK100.toString());
		assertEquals("10.00 EUR", EUR10.toString());
		assertEquals("0.00 SEK", SEK0.toString());
		assertEquals("-100.00 SEK", SEKn100.toString());
	}

	@Test
	public void testGlobalValue() {
		/* universalValue delegates to currency; 10000 SEK at 0.15 -> 1500. */
		assertEquals(Integer.valueOf(1500), SEK100.universalValue());
		assertEquals(Integer.valueOf(1500), EUR10.universalValue());
	}

	@Test
	public void testEqualsMoney() {
		/* Equality by universal value: 100.00 SEK and 10.00 EUR have same universal value (1500). */
		assertTrue(SEK100.equals(EUR10));
		assertFalse(SEK100.equals(SEK200));
		assertTrue(SEK0.equals(EUR0));
	}

	@Test
	public void testAdd() {
		/* Add converts other to this currency and sums. SEK100 + EUR10 = 100+100 = 200 SEK (same value). */
		Money sum = SEK100.add(EUR10);
		assertEquals(Integer.valueOf(20000), sum.getAmount());
		assertSame(SEK, sum.getCurrency());
		Money zeroSum = SEK0.add(EUR0);
		assertEquals(Integer.valueOf(0), zeroSum.getAmount());
	}

	@Test
	public void testSub() {
		/* Subtract converts other to this currency. SEK200 - EUR10 = 20000 - 10000 = 10000 SEK. */
		Money diff = SEK200.sub(EUR10);
		assertEquals(Integer.valueOf(10000), diff.getAmount());
		assertSame(SEK, diff.getCurrency());
	}

	@Test
	public void testIsZero() {
		/* isZero true only when amount is 0. */
		assertTrue(SEK0.isZero());
		assertTrue(EUR0.isZero());
		assertFalse(SEK100.isZero());
		assertFalse(SEKn100.isZero());
	}

	@Test
	public void testNegate() {
		/* negate returns new Money with negated amount, same currency. */
		Money neg = SEK100.negate();
		assertEquals(Integer.valueOf(-10000), neg.getAmount());
		assertSame(SEK, neg.getCurrency());
		assertEquals(Integer.valueOf(10000), SEKn100.negate().getAmount());
	}

	@Test
	public void testCompareTo() {
		/* compareTo by universal value: 0 equal, negative this < other, positive this > other. */
		assertTrue(SEK100.compareTo(EUR10) == 0);
		assertTrue(SEK100.compareTo(SEK200) < 0);
		assertTrue(SEK200.compareTo(SEK100) > 0);
		assertTrue(SEK0.compareTo(EUR0) == 0);
	}
}

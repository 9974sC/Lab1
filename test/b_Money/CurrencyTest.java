package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CurrencyTest {
	Currency SEK, DKK, NOK, EUR;
	
	@Before
	public void setUp() throws Exception {
		/* Setup currencies with exchange rates */
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
	}

	@Test
	public void testGetName() {
		/* Each currency must return the name passed to the constructor. */
		assertEquals("SEK", SEK.getName());
		assertEquals("DKK", DKK.getName());
		assertEquals("EUR", EUR.getName());
	}
	
	@Test
	public void testGetRate() {
		/* Rates from setUp must be returned unchanged. */
		assertEquals(0.15, SEK.getRate(), 0.0001);
		assertEquals(0.20, DKK.getRate(), 0.0001);
		assertEquals(1.5, EUR.getRate(), 0.0001);
	}
	
	@Test
	public void testSetRate() {
		/* setRate must update the rate; getRate must reflect the new value. */
		SEK.setRate(0.25);
		assertEquals(0.25, SEK.getRate(), 0.0001);
		SEK.setRate(0.15);
	}
	
	@Test
	public void testGlobalValue() {
		/* universalValue(amount) = amount * rate (integer). Amounts use last two digits as decimals. */
		assertEquals(Integer.valueOf(1500), SEK.universalValue(10000));
		assertEquals(Integer.valueOf(300), EUR.universalValue(200));
	}
	
	@Test
	public void testValueInThisCurrency() {
		/* Convert from other currency: universal value of amount in other, then divide by this rate. */
		/* 10000 SEK = 100.00 SEK -> universal 1500. In EUR at 1.5: 1500/1.5 = 1000 (10.00 EUR). */
		assertEquals(Integer.valueOf(1000), EUR.valueInThisCurrency(10000, SEK));
		assertEquals(Integer.valueOf(10000), SEK.valueInThisCurrency(1000, EUR));
	}

}

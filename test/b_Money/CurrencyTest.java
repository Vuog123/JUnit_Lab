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
		assertEquals("SEK", SEK.getName());
		assertEquals("DKK", DKK.getName());
		assertEquals("EUR", EUR.getName());
	}
	
	@Test
	public void testGetRate() {
		assertEquals((Double)0.15, SEK.getRate());
		assertEquals((Double)0.20, DKK.getRate());
		assertEquals((Double)1.5, EUR.getRate());
	}
	
	@Test
	public void testSetRate() {
		SEK.setRate(0.5);
		assertEquals(0.5, SEK.getRate(), 0.0001);
	}
	
	@Test
	public void testGlobalValue() {
		assertEquals((Integer)150, SEK.universalValue(1000));
		assertEquals((Integer)200, DKK.universalValue(1000));
		assertEquals((Integer)1500, EUR.universalValue(1000));
	}
	
	@Test
	public void testValueInThisCurrency() {
		assertEquals((Integer)600, SEK.valueInThisCurrency(450, DKK));
		assertEquals((Integer)1500, DKK.valueInThisCurrency(200, EUR));
		assertEquals((Integer)100, EUR.valueInThisCurrency(1000, SEK));
	}

}

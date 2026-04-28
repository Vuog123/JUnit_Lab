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
		assertEquals("Nordea", Nordea.getName());
		assertEquals("SweBank", SweBank.getName());
		assertEquals("DanskeBank", DanskeBank.getName());
	}

	@Test
	public void testGetCurrency() {
		assertEquals(SEK, Nordea.getCurrency());
		assertEquals(SEK, SweBank.getCurrency());
		assertEquals(DKK, DanskeBank.getCurrency());
	}

	@Test
	public void testOpenAccount() throws AccountExistsException, AccountDoesNotExistException {
		try
		{
			Nordea.openAccount("Bob");
			fail("Fail.");
		}
		catch (AccountExistsException e)
		{
		}
		
		SweBank.openAccount("babababa");
	}

	@Test
	public void testDeposit() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(2000, SEK));
		Integer bal = SweBank.getBalance("Bob");
		assertEquals((Integer)2000, bal);

		try
		{
			SweBank.deposit("Bob123", new Money(10000, SEK));
			fail("Fail.");
		}
		catch (AccountDoesNotExistException e)
		{
		}
	}

	@Test
	public void testWithdraw() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(2000, SEK));
		SweBank.withdraw("Bob", new Money(1000, SEK));
		Integer newBal = SweBank.getBalance("Bob");
		assertEquals((Integer)1000, newBal);

		try
		{
			SweBank.withdraw("Bob123", new Money(10000, SEK));
			fail("Fail.");
		}
		catch (AccountDoesNotExistException e)
		{
		}
	}
	
	@Test
	public void testGetBalance() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(2000, SEK));
		Integer b = SweBank.getBalance("Bob");
		assertEquals((Integer)2000, b);

		try
		{
			SweBank.getBalance("Bobbbbbbbb");
			fail("Fail.");
		}
		catch (AccountDoesNotExistException e)
		{
		}
	}
	
	@Test
	public void testTransfer() throws AccountDoesNotExistException {
		Integer balance;

		SweBank.deposit("Bob", new Money(10000, SEK));
		balance = SweBank.getBalance("Bob");
		assertEquals((Integer)10000, balance);
		balance = SweBank.getBalance("Ulrika");
		assertEquals((Integer)0, balance);
		
		SweBank.transfer("Bob", "Ulrika", new Money(5000, SEK));
		balance = SweBank.getBalance("Bob");
		assertEquals((Integer)5000, balance);
		balance = SweBank.getBalance("Ulrika");
		assertEquals((Integer)5000, balance);

		SweBank.deposit("Bob", new Money(5000, SEK));
		balance = SweBank.getBalance("Bob");
		assertEquals((Integer)10000, balance);
		balance = DanskeBank.getBalance("Gertrud");
		assertEquals((Integer)0, balance);
		
		SweBank.transfer("Bob", DanskeBank, "Gertrud", new Money(2000, SEK));
		balance = SweBank.getBalance("Bob");
		assertEquals((Integer)8000, balance);
		balance = DanskeBank.getBalance("Gertrud");
		assertEquals((Integer)1500, balance);
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		try
		{
			SweBank.addTimedPayment("Bob123", "buy", 40, 200, new Money(5000, SEK), DanskeBank, "Gertrud");
			fail("Fail.");
		}
		catch (AccountDoesNotExistException e)
		{
		}	

		try
		{
			SweBank.removeTimedPayment("Bob123","buy");
			fail("Fail.");
		}
		catch (AccountDoesNotExistException e)
		{
		}
		
		SweBank.addTimedPayment("Bob", "buy", 40, 200, new Money(5000, SEK), DanskeBank, "Gertrud");
		SweBank.removeTimedPayment("Bob", "buy");
	}
	}


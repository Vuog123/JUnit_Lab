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
		DKK = new Currency("DKK", 0.20);
		SweBank = new Bank("SweBank", SEK);
		SweBank.openAccount("Alice");
		testAccount = new Account("Hans", SEK);
		testAccount.deposit(new Money(10000000, SEK));

		SweBank.deposit("Alice", new Money(1000000, SEK));
	}
	
	@Test
	public void testAddRemoveTimedPayment() {
		assertFalse(testAccount.timedPaymentExists("buy"));
		
		testAccount.addTimedPayment("buy", 15, 5, new Money(2000, SEK), SweBank, "Alice");
		assertTrue(testAccount.timedPaymentExists("buy"));
		
		testAccount.removeTimedPayment("buy");
		assertFalse(testAccount.timedPaymentExists("buy"));
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		Integer amount;
		
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)10000000, amount);
		amount = SweBank.getBalance("Alice");
		assertEquals((Integer)1000000, amount);

		testAccount.addTimedPayment("buy", 0, 0, new Money(10000, SEK), SweBank, "Alice");
		for (int i = 0; i < 10; ++i)
		{
			testAccount.tick();
		}
		
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)(10000000 - 100000), amount);
		amount = SweBank.getBalance("Alice");
		assertEquals((Integer)(1000000 + 100000), amount);
		
		testAccount.addTimedPayment("buy", 0, 0, new Money(10000, SEK), SweBank, "AlasdfXXXice");
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)(10000000 - 100000), amount);
	}

	@Test
	public void testAddWithdraw() {
		Integer amount;
		
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)10000000, amount);

		testAccount.deposit(new Money(50000, SEK));
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)10050000, amount);

		testAccount.withdraw(new Money(20000, SEK));
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)10030000, amount);

		testAccount.withdraw(new Money(10030000, SEK));
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)0, amount);

		testAccount.deposit(new Money(2000, DKK));
		amount = testAccount.getBalance().getAmount();
		assertEquals((Integer)2666, amount);
	}
	
	@Test
	public void testGetBalance() {
		assertTrue((new Money(10000000, SEK)).equals(testAccount.getBalance()));
	}
}

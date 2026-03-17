package model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import bank.app.model.Account;
import bank.app.model.AccountStatus;
import bank.app.model.Currency;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестирования {@link Account}
 *
 * @author Denis Dugin
 */
class AccountTest {

  @Test
  void createAccountSuccessTest() {
    String validAccNum = "40817810000001234567";
    String validBik = "044525225";
    Currency currency = Currency.RUB;

    Account account = new Account(validAccNum, validBik, currency);

    assertAll(
        () -> assertEquals(validAccNum, account.getAccountNumber()),
        () -> assertEquals(validBik, account.getBik()),
        () -> assertEquals(currency, account.getCurrency()),
        () -> assertEquals(BigDecimal.ZERO, account.getBalance()),
        () -> assertEquals(AccountStatus.OPENED, account.getStatus())
    );
  }

  @Test
  void createAccountErrorTest() {
    String invalidAccNum = "40817ABC810";
    String bik = "044525225";

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Account(invalidAccNum, bik, Currency.RUB));

    assertEquals("Account number must contain only digits.", exception.getMessage());
  }

  @Test
  void createAccountErrorTestV2() {
    String accNum = "12345";
    String invalidBik = "04452";

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Account(accNum, invalidBik, Currency.USD));

    assertEquals("BIK must contain exactly 9 digits.", exception.getMessage());
  }

  @Test
  void createAccountErrorTestV3() {
    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Account("12345", "044525225", null)
    );

    assertEquals("Currency must be specified.", exception.getMessage());
  }

  @Test
  void createAccountErrorTestV4() {
    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Account(null, "044525225", Currency.EUR)
    );

    assertEquals("Account number must contain only digits.", exception.getMessage());
  }

}

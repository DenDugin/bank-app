package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import bank.app.model.Account;
import bank.app.model.Currency;
import bank.app.service.PaymentService;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестирования {@link PaymentService}
 *
 * @author Denis Dugin
 */
class PaymentServiceTest {

  private PaymentService paymentService;

  @BeforeEach
  void setUp() {
    paymentService = new PaymentService();
  }

  @Test
  void executeTransferTest() {
    Account from = new Account("480012345678901234567", "044525225", Currency.RUB);
    from.setBalance(new BigDecimal("101.01"));

    Account to = new Account("480012345678901234568", "044525225", Currency.RUB);
    to.setBalance(new BigDecimal("2.00"));

    BigDecimal amount = new BigDecimal("100.00");

    paymentService.executeTransfer(from, to, amount);

    assertEquals(new BigDecimal("1.01"), from.getBalance());
    assertEquals(new BigDecimal("102.00"), to.getBalance());
  }

  @Test
  void executeDepositTest() {
    Account account = new Account("480012345678901234567", "044525225", Currency.RUB);
    account.setBalance(new BigDecimal("101.01"));
    BigDecimal depositAmount = new BigDecimal("98.99");

    paymentService.executeDeposit(account, depositAmount);

    assertEquals(new BigDecimal("200.00"), account.getBalance());
  }

  @Test
  void transferInsufficientFundsTest() {
    Account from = new Account("1", "044525225", Currency.RUB);
    from.setBalance(new BigDecimal("10.00"));
    Account to = new Account("2", "044525225", Currency.RUB);

    BigDecimal amount = new BigDecimal("100.00");

    assertThrows(IllegalStateException.class, () ->
        paymentService.executeTransfer(from, to, amount)
    );

    assertEquals(new BigDecimal("10.00"), from.getBalance());
  }

  @Test
  void transferNegativeAmountTest() {
    Account from = new Account("1", "044525225", Currency.RUB);
    Account to = new Account("2", "044525225", Currency.RUB);
    BigDecimal amount = new BigDecimal("-50.00");

    assertThrows(IllegalArgumentException.class, () ->
        paymentService.executeTransfer(from, to, amount)
    );
  }
}

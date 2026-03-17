package bank.app.service;

import bank.app.model.Account;
import java.math.BigDecimal;

/**
 * Сервис для работы с платежами
 *
 * @author Denis Dugin
 */
public class PaymentService {

  /**
   * Осуществляет перевод денежных средств между двумя счетами.
   * Проверяет:
   * <ul>
   *     <li>Положительность суммы перевода</li>
   *     <li>Достаточность средств на балансе отправителя</li>
   *     <li>Невозможность перевода самому себе</li>
   * </ul>
   */
  public void executeTransfer(Account from, Account to, BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Transfer amount must be positive.");
    }
    if (from.getBalance().compareTo(amount) < 0) {
      throw new IllegalStateException("Insufficient funds on the sender's account.");
    }
    if (from.equals(to)) {
      throw new IllegalArgumentException("Cannot transfer money to the same account.");
    }

    from.setBalance(from.getBalance().subtract(amount));
    to.setBalance(to.getBalance().add(amount));
  }

  /**
   * Выполняет зачисление средств на конкретный счет.
   *
   * @param targetAccount счет для пополнения.
   * @param amount        сумма пополнения.
   */
  public void executeDeposit(Account targetAccount, BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("The deposit amount must be greater than zero.");
    }
    if (targetAccount == null) {
      throw new IllegalArgumentException("Account cannot be null.");
    }

    BigDecimal newBalance = targetAccount.getBalance().add(amount);
    targetAccount.setBalance(newBalance);
  }

}

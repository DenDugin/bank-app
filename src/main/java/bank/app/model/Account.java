package bank.app.model;

import bank.app.validator.ValidatorUtils;
import java.math.BigDecimal;

/**
 * Банковский счет
 *
 * @author Denis Dugin
 */
public class Account {

  private String accountNumber; // Уникальный
  private BigDecimal balance;
  private AccountStatus status;
  private String bik;
  private Currency currency;

  public Account(String accountNumber, String bik, Currency currency) {

    ValidatorUtils.validateAccount(accountNumber);
    ValidatorUtils.validateBik(bik);
    ValidatorUtils.validateCurrency(currency == null ? null : currency.name());

    this.accountNumber = accountNumber;
    this.bik = bik;
    this.currency = currency;
    this.balance = BigDecimal.ZERO;
    this.status = AccountStatus.OPENED;
  }

  public String getAccountNumber() {
    return accountNumber;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  public AccountStatus getStatus() {
    return status;
  }

  public void setStatus(AccountStatus status) {
    this.status = status;
  }

  public Currency getCurrency() {
    return currency;
  }

  public String getBik() {
    return bik;
  }

  @Override
  public String toString() {
    return "№" + accountNumber + " [" + currency + "] - Баланс: " + balance + " (" + status + ")";
  }

}

package bank.app.model;

import bank.app.validator.ValidatorUtils;
import java.util.ArrayList;
import java.util.List;

/**
 * Клиент банка
 *
 * @author Denis Dugin
 */
public class Client {

  private String fullName;
  private String phoneNumber; // Уникальный
  private String inn;
  private String address;
  private List<Account> accounts = new ArrayList<>();

  public Client(String fullName, String phoneNumber, String inn, String address) {

    ValidatorUtils.validateFullName(fullName);
    ValidatorUtils.validatePhone(phoneNumber);
    ValidatorUtils.validateInn(inn);
    ValidatorUtils.validateAddress(address);

    this.fullName = fullName;
    this.phoneNumber = phoneNumber;
    this.inn = inn;
    this.address = address;
  }

  public String getFullName() {
    return fullName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public List<Account> getAccounts() {
    return accounts;
  }

  public void addAccount(Account account) {
    this.accounts.add(account);
  }

  @Override
  public String toString() {
    return fullName + " (phone: " + phoneNumber + ")";
  }

}

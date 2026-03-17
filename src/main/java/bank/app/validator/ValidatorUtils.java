package bank.app.validator;

import bank.app.model.Currency;

/**
 * Класс для валидации данных
 *
 * @author Denis Dugin
 */
public class ValidatorUtils {

  private ValidatorUtils() {
    throw new IllegalStateException("Utility class");
  }

  public static void validateFullName(String name) {
    if (name == null || name.trim().split("\\s+").length < 2) {
      throw new IllegalArgumentException("Full name must contain at least 2 words.");
    }
  }

  public static void validatePhone(String phone) {
    if (phone == null || !phone.matches("\\d+")) {
      throw new IllegalArgumentException("Phone number must contain only digits.");
    }
  }

  public static void validateInn(String inn) {
    if (inn == null || !inn.matches("\\d{12}")) {
      throw new IllegalArgumentException("INN must contain exactly 12 digits");
    }
  }

  public static void validateAddress(String address) {
    if (address == null || address.trim().isEmpty()) {
      throw new IllegalArgumentException("Residential address cannot be empty");
    }
  }

  public static void validateAccount(String account) {
    if (account == null || !account.matches("\\d+")) {
      throw new IllegalArgumentException("Account number must contain only digits.");
    }
  }

  public static void validateBik(String bik) {
    if (bik == null || !bik.matches("\\d{9}")) {
      throw new IllegalArgumentException("BIK must contain exactly 9 digits.");
    }
  }

  public static void validateCurrency(String currency) {
    if (currency == null) {
      throw new IllegalArgumentException("Currency must be specified.");
    }
    for (Currency c : Currency.values()) {
      if (c.name().equalsIgnoreCase(currency)) {
        return;
      }
    }
    throw new IllegalArgumentException("Currency " + currency + " is not supported.");
  }

}

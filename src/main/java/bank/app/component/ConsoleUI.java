package bank.app.component;

import bank.app.model.Account;
import bank.app.model.AccountStatus;
import bank.app.model.Client;
import bank.app.model.Currency;
import bank.app.service.AccountService;
import bank.app.service.ClientService;
import bank.app.service.PaymentService;
import bank.app.validator.ValidatorUtils;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * Класс пользовательского интерфейса для взаимодействия с банковской системой через консоль. Обеспечивает ввод данных, валидацию и вызов
 * соответствующих бизнес-сервисов.
 *
 * @author Denis Dugin
 */
public class ConsoleUI {

  private final Scanner scanner;
  private final ClientService clientService;
  private final AccountService accountService;
  private final PaymentService paymentService;

  public ConsoleUI(Scanner scanner, ClientService clientService,
      AccountService accountService, PaymentService paymentService) {
    this.scanner = scanner;
    this.clientService = clientService;
    this.accountService = accountService;
    this.paymentService = paymentService;
  }

  /**
   * Запускает главный цикл приложения. Отображает меню и обрабатывает выбор пользователя до момента выхода из программы.
   */
  public void start() {
    while (true) {
      System.out.println("\n--- MENU ---");
      System.out.println("1. Create client");
      System.out.println("2. Create account");
      System.out.println("3. Close account");
      System.out.println("4. Transfer Money");
      System.out.println("5. Deposit money");
      System.out.println("0. Exit");
      System.out.print("Select an option: ");
      String choice = scanner.nextLine();

      try {
        switch (choice) {
          case "1" -> handleCreateClient();
          case "2" -> handleCreateAccount();
          case "3" -> handleCloseAccount();
          case "4" -> handleTransferMoney();
          case "5" -> handleDepositMoney();
          case "0" -> System.exit(0);
          default -> System.out.println("Invalid option. Try again.");
        }
      } catch (Exception e) {
        System.out.println("Operation failed: " + e.getMessage());
      }
    }
  }

  /**
   * Обрабатывает процесс создания нового клиента. Осуществляет пошаговый ввод ФИО, телефона, ИНН и адреса с мгновенной валидацией.
   */
  private void handleCreateClient() {
    try {
      String name = askField("Enter full name: ", ValidatorUtils::validateFullName);

      String phone = askField("Enter your phone number (unique): ", phoneInput -> {
        ValidatorUtils.validatePhone(phoneInput);
        if (clientService.isPhoneExists(phoneInput)) {
          throw new IllegalArgumentException("This phone is already registered.");
        }
      });

      String inn = askField("Enter INN (12 digits): ", ValidatorUtils::validateInn);
      String address = askField("Enter address: ", ValidatorUtils::validateAddress);

      // Передаем ЧИСТЫЕ данные в сервис
      clientService.createClient(name, phone, inn, address);
    } catch (Exception e) {
      System.out.println("Error while CreateClient: " + e.getMessage());
    }
  }

  /**
   * Обрабатывает процесс открытия нового счета для существующего клиента. Позволяет выбрать клиента из списка и ввести параметры счета
   * (номер, БИК, валюта).
   */
  private void handleCreateAccount() {
    try {
      List<Client> allClients = clientService.getClients();
      if (allClients.isEmpty()) {
        System.out.println("No clients found. Please create a client first.");
        return;
      }

      System.out.println("Select a client for the new account:");
      Client selectedClient = selectFromList(allClients);

      String account = askField("Enter your account number (unique): ", ValidatorUtils::validateAccount);
      String bik = askField("Enter BIC: ", ValidatorUtils::validateBik);
      String currency = askField("Select currency (RUB, EUR, USD):", ValidatorUtils::validateCurrency);

      accountService.createAccount(selectedClient, account, bik, Currency.valueOf(currency.toUpperCase()));
    } catch (Exception e) {
      System.out.println("Error while CreateAccount:" + e.getMessage());
    }
  }

  /**
   * Обрабатывает процесс закрытия существующего счета. Отображает только тех клиентов, у которых есть открытые счета.
   */
  private void handleCloseAccount() {
    try {
      List<Client> activeClients = accountService.getClientsWithOpenAccounts();

      if (activeClients.isEmpty()) {
        System.out.println("No clients with open accounts found.");
        return;
      }

      System.out.println("Select a client:");
      Client selectedClient = selectFromList(activeClients);

      List<Account> openAccounts = selectedClient.getAccounts().stream()
          .filter(account -> account.getStatus() == AccountStatus.OPENED)
          .toList();

      System.out.println("Select an account to close:");
      Account selectedAccount = selectFromList(openAccounts);
      accountService.closeAccount(selectedAccount);
    } catch (Exception e) {
      System.out.println("Error while CloseAccount:" + e.getMessage());
    }
  }

  /**
   * Обрабатывает процесс перевода денежных средств между счетами. Запрашивает выбор отправителя, получателя и сумму перевода.
   */
  private void handleTransferMoney() {
    try {
      List<Account> allOpenAccounts = accountService.getAllOpenAccounts();

      if (allOpenAccounts.size() < 2) {
        System.out.println("Error: Not enough open accounts for transfer (minimum 2 required).");
        return;
      }

      System.out.println("Select sender account:");
      Account from = selectFromList(allOpenAccounts);

      System.out.println("Select recipient account:");
      Account to = selectFromList(allOpenAccounts);

      BigDecimal amount = askBigDecimal("Enter the transfer amount: ");

      paymentService.executeTransfer(from, to, amount);
      System.out.println("Transfer completed successfully.");
      System.out.println("New balance (sender): " + from.getBalance());
    } catch (Exception e) {
      System.out.println("Error while TransferMoney: " + e.getMessage());
    }
  }

  /**
   * Обрабатывает процесс зачисления денежных средств на счет. Позволяет выбрать счет и ввести сумму депозита.
   */
  private void handleDepositMoney() {
    try {
      List<Account> allOpenAccounts = accountService.getAllOpenAccounts();

      if (allOpenAccounts.isEmpty()) {
        System.out.println("Error: There are no open accounts for crediting in the system.");
        return;
      }

      System.out.println("Select an account to deposit funds to:");
      Account targetAccount = selectFromList(allOpenAccounts);

      BigDecimal amount = askBigDecimal("Enter the amount: ");

      paymentService.executeDeposit(targetAccount, amount);

      System.out.println("Success! Funds have been credited.");
      System.out.println("Account: " + targetAccount.getAccountNumber() +
          " | New Balance: " + targetAccount.getBalance());
    } catch (IllegalArgumentException e) {
      System.out.println("Error: " + e.getMessage());
    } catch (Exception e) {
      System.out.println("Error while deposit money: " + e.getMessage());
    }
  }

  /**
   * Вспомогательный метод для циклического запроса данных у пользователя до прохождения валидации.
   *
   * @param prompt    сообщение, отображаемое пользователю перед вводом
   * @param validator логика валидации в формате Consumer, выбрасывающая IllegalArgumentException при ошибке
   * @return валидную строку, введенную пользователем
   */
  private String askField(String prompt, Consumer<String> validator) {
    while (true) {
      try {
        System.out.print(prompt);
        String input = scanner.nextLine();
        validator.accept(input);
        return input;
      } catch (IllegalArgumentException e) {
        System.out.println("Invalid input: " + e.getMessage() + " Try again.");
      }
    }
  }

  /**
   * Вспомогательный метод для безопасного ввода денежных сумм. Гарантирует ввод положительного числа в формате BigDecimal.
   *
   * @param prompt сообщение, отображаемое пользователю перед вводом
   * @return валидный положительный объект BigDecimal
   */
  private BigDecimal askBigDecimal(String prompt) {
    while (true) {
      System.out.print(prompt);
      try {
        BigDecimal amount = new BigDecimal(scanner.nextLine());
        if (amount.signum() <= 0) {
          System.out.println("Error: Amount must be greater than zero. Try again.");
          continue;
        }
        return amount;
      } catch (NumberFormatException e) {
        System.out.println("Error: Please enter a valid decimal number.");
      }
    }
  }

  /**
   * Универсальный метод для выбора элемента из списка по его порядковому номеру. Осуществляет проверку на корректность введенного индекса.
   *
   * @param <T>  тип объектов в списке
   * @param list список объектов для отображения
   * @return выбранный пользователем объект из списка
   */
  private <T> T selectFromList(List<T> list) {
    while (true) {
      for (int i = 0; i < list.size(); i++) {
        System.out.println((i + 1) + ". " + list.get(i));
      }
      System.out.print("Enter number: ");
      try {
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        if (idx >= 0 && idx < list.size()) {
          return list.get(idx);
        }
        System.out.println("Invalid selection. Please try again.");
      } catch (NumberFormatException e) {
        System.out.println("Error: Please enter a valid number.");
      }
    }
  }

}

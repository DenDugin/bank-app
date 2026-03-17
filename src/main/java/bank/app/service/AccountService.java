package bank.app.service;

import bank.app.model.Account;
import bank.app.model.AccountStatus;
import bank.app.model.Client;
import bank.app.model.Currency;
import java.util.List;

/**
 * Сервис для работы со счётом
 *
 * @author Denis Dugin
 */
public class AccountService {

  private final ClientService clientService;

  public AccountService(ClientService clientService) {
    this.clientService = clientService;
  }

  /**
   * Открывает новый счет для выбранного клиента. Проверяет уникальность номера счета по всей системе. Позволяет выбрать валюту (RUB, EUR,
   * USD).
   */
  public void createAccount(Client client, String accountNumber, String bik, Currency currency) {
    if (clientService.getClients().isEmpty()) {
      System.out.println("No clients found.");
      return;
    }

    boolean exists = clientService.getClients().stream()
        .flatMap(clients -> clients.getAccounts().stream())
        .anyMatch(account -> account.getAccountNumber().equals(accountNumber));

    if (exists) {
      System.out.println("Error: An account with this number already exists!");
      return;
    }
    Account account = new Account(accountNumber, bik, currency);

    client.addAccount(account);
    System.out.println("The account has been created successfully.");
  }

  /**
   * Переводит статус выбранного счета в состояние CLOSED. Выводит список только тех клиентов, у которых есть открытые счета.
   */
  public void closeAccount(Account account) {
    try {
      if (account.getStatus() == AccountStatus.CLOSED) {
        throw new IllegalStateException("Account is already closed");
      }

      account.setStatus(AccountStatus.CLOSED);
      System.out.println("The account has been closed successfully.");
    } catch (Exception e) {
      System.out.println("Error while closeAccount: " + e.getMessage());
    }
  }

  /**
   * Получает список клиентов, у которых есть хотя бы один открытый счет.
   */
  public List<Client> getClientsWithOpenAccounts() {
    return clientService.getClients().stream()
        .filter(c -> c.getAccounts().stream()
            .anyMatch(a -> a.getStatus() == AccountStatus.OPENED))
        .toList();
  }

  /**
   * Находит все счета со статусом OPENED среди всех клиентов.
   *
   * @return Список всех активных счетов в системе.
   */
  public List<Account> getAllOpenAccounts() {
    return clientService.getClients().stream()
        .flatMap(client -> client.getAccounts().stream())
        .filter(account -> account.getStatus() == AccountStatus.OPENED)
        .toList();
  }

}

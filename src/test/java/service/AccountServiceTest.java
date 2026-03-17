package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import bank.app.model.Account;
import bank.app.model.AccountStatus;
import bank.app.model.Client;
import bank.app.model.Currency;
import bank.app.service.AccountService;
import bank.app.service.ClientService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестирования {@link ClientService}
 *
 * @author Denis Dugin
 */
class AccountServiceTest {

  private ClientService clientService;
  private AccountService accountService;

  @BeforeEach
  void setUp() {
    clientService = mock(ClientService.class);
    accountService = new AccountService(clientService);
  }

  @Test
  void registerAccountTest() {
    Client client = new Client("Ivan Ivanov", "89001112233", "012345678910", "Omsk, Central st");
    when(clientService.getClients()).thenReturn(List.of(client));

    String accNum = "480012345678901234567";
    String bik = "044525225";
    accountService.createAccount(client, accNum, bik, Currency.RUB);

    assertEquals(1, client.getAccounts().size());
    assertEquals(accNum, client.getAccounts().getFirst().getAccountNumber());
    assertEquals(Currency.RUB, client.getAccounts().getFirst().getCurrency());
  }

  @Test
  void closeAccountTest() {
    Account account = new Account("480012345678901234567", "044525225", Currency.RUB);
    assertEquals(AccountStatus.OPENED, account.getStatus());

    accountService.closeAccount(account);

    assertEquals(AccountStatus.CLOSED, account.getStatus());
  }

  @Test
  void getAllOpenAccountsTest() {
    Client client = new Client("Ivan Ivanov", "89001112233", "012345678910", "Omsk, Central st");
    Account openAcc = new Account("11111111111111111111", "044525225", Currency.RUB);
    Account closedAcc = new Account("22222222222222222222", "044525225", Currency.RUB);

    closedAcc.setStatus(AccountStatus.CLOSED);
    client.addAccount(openAcc);
    client.addAccount(closedAcc);

    when(clientService.getClients()).thenReturn(List.of(client));

    List<Account> openAccounts = accountService.getAllOpenAccounts();

    assertEquals(1, openAccounts.size());
    assertEquals("11111111111111111111", openAccounts.getFirst().getAccountNumber());
  }

}

package bank.app;

import bank.app.component.ConsoleUI;
import bank.app.service.AccountService;
import bank.app.service.ClientService;
import bank.app.service.PaymentService;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * @author Denis Dugin
 */
public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    ClientService clientService = new ClientService();
    PaymentService paymentService = new PaymentService();
    AccountService accountService = new AccountService(clientService);

    ConsoleUI consoleUI = new ConsoleUI(scanner, clientService, accountService, paymentService);
    consoleUI.start();
  }
}
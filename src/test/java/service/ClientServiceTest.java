package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import bank.app.model.Client;
import bank.app.service.ClientService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестирования {@link ClientService}
 *
 * @author Denis Dugin
 */
class ClientServiceTest {

  private ClientService clientService;

  @BeforeEach
  void setUp() {
    clientService = new ClientService();
  }

  @Test
  void createClientTest() {
    clientService.createClient("Ivan Ivanov", "89001112233", "012345678910", "Omsk, Central st");

    List<Client> clients = clientService.getClients();

    assertEquals(1, clients.size());
    assertEquals("89001112233", clients.get(0).getPhoneNumber());
    assertEquals("Ivan Ivanov", clients.get(0).getFullName());
  }

  @Test
  void createClientValidationErrorTest() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      clientService.createClient("Ivan Ivanov", "89001112233", "123", "Omsk");
    });

    assertEquals("INN must contain exactly 12 digits", exception.getMessage());
    assertEquals(0, clientService.getClients().size(), "Client with invalid INN should not be added to the list");
  }

  @Test
  void isPhoneExistsTest() {
    clientService.createClient("Ivan Ivanov", "777", "012345678910", "Omsk");

    assertTrue(clientService.isPhoneExists("777"));
    assertFalse(clientService.isPhoneExists("888"));
  }
}

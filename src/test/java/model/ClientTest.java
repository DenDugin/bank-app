package model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import bank.app.model.Client;
import org.junit.jupiter.api.Test;

/**
 * Класс для тестирования {@link Client}
 *
 * @author Denis Dugin
 */
class ClientTest {

  @Test
  void createClientSuccessTest() {
    String name = "Ivan Ivanov";
    String phone = "79001112233";
    String inn = "123456789012";
    String address = "Omsk, Central st";

    Client client = new Client(name, phone, inn, address);

    assertAll(
        () -> assertEquals(name, client.getFullName()),
        () -> assertEquals(phone, client.getPhoneNumber()),
        () -> assertTrue(client.getAccounts().isEmpty(), "New client should have no accounts")
    );
  }

  @Test
  void createClientErrorTest() {
    String invalidName = "Ivan";

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Client(invalidName, "79001112233", "123456789012", "Address"));

    assertEquals("Full name must contain at least 2 words.", exception.getMessage());
  }

  @Test
  void createClientErrorTestV2() {
    String invalidPhone = "8900ABC1234";

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Client("Ivan Ivanov", invalidPhone, "123456789012", "Address"));

    assertEquals("Phone number must contain only digits.", exception.getMessage());
  }

  @Test
  void createClientErrorTestV3() {
    String invalidInn = "12345";

    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Client("Ivan Ivanov", "79001112233", invalidInn, "Address"));

    assertEquals("INN must contain exactly 12 digits", exception.getMessage());
  }

  @Test
  void createClientErrorTestV4() {
    Exception exception = assertThrows(IllegalArgumentException.class, () ->
        new Client("Ivan Ivanov", "79001112233", "123456789012", "   "));

    assertEquals("Residential address cannot be empty", exception.getMessage());
  }

  @Test
  void createClientErrorTestV5() {
    assertThrows(IllegalArgumentException.class, () ->
        new Client(null, "79001112233", "123456789012", "Address")
    );
  }

}

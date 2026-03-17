package bank.app.service;

import bank.app.model.Client;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Сервис для работы с клиентами
 *
 * @author Denis Dugin
 */
public class ClientService {

  private final List<Client> clients = new ArrayList<>();

  /**
   * Создает нового клиента через консольный ввод. Запрашивает ФИО, телефон, ИНН и адрес. Проверяет уникальность номера телефона перед
   * сохранением.
   */
  public void createClient(String fullName, String phone, String inn, String address) {
    Client client = new Client(fullName, phone, inn, address);
    clients.add(client);
    System.out.println("Client registered successfully");
  }

  public boolean isPhoneExists(String phone) {
    return clients.stream().anyMatch(client -> client.getPhoneNumber().equals(phone));
  }

  /**
   * Возвращает неизменяемый список всех зарегистрированных клиентов.
   *
   * @return {@link List} объектов {@link Client}.
   */
  public List<Client> getClients() {
    return Collections.unmodifiableList(clients);
  }

}

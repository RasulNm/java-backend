package nurmagomedov.dev.banking.services;

import nurmagomedov.dev.banking.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Service
public class UserService {

    private final List<User> users;
    private int nextUserId;
    private final double defaultAmount;

    public UserService(@Value("${account.default-amount}") double defaultAmount, List<User> users) {
        this.defaultAmount = defaultAmount;
        this.users = users;
        this.nextUserId = 1;
    }

    // создания пользователя
    public void createUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter login for new user:\n>");
        String login = scanner.nextLine();
        for (User user : users) {
            if (user.getLogin().equals(login)) {
                throw new IllegalArgumentException("Ошибка: такой логин уже существует.");
            }
        }
        User user = new User(nextUserId++, login, new ArrayList<>());
        int maxId = getMaxAccountId() + 1;
        Account account = new Account(maxId, user.getId(), defaultAmount);
        user.getAccountList().add(account);
        users.add(user);
        System.out.println("User created: " + user);
    }

    // получения списка всех пользователей
    public void getAllUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }

    // максимальное id среди всех аккаунтов
    public int getMaxAccountId() {
        return users.stream().flatMap(user -> user.getAccountList().stream())
                .mapToInt(Account::getId)
                .max()
                .orElse(0);
    }

    // поиск пользователя по ID
    public User getUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        throw new IllegalArgumentException("Ошибка: User с id " + id + " не найден.");
    }

    // поиск аккаунта по ID
    public Account getAccountById(int id) {
        return users.stream().flatMap(user -> user.getAccountList().stream())
                .filter(account -> account.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Ошибка: аккаунт с id " + id + " не найден."));
    }
}
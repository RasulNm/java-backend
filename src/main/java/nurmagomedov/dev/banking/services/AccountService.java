package nurmagomedov.dev.banking.services;

import nurmagomedov.dev.banking.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class AccountService {

    private final UserService userService;
    private final double defaultAmount;

    public AccountService(
            UserService userService,
            @Value("${account.default-amount}") double defaultAmount
    ) {
        this.userService = userService;
        this.defaultAmount = defaultAmount;
    }

    // создание счета
    public void createAccount() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the user id for which to create an account:\n>");
        int id = scanner.nextInt();
        User user = userService.getUserById(id);
        int maxId = userService.getMaxAccountId() + 1;
        Account account = new Account(maxId, id, defaultAmount);
        user.getAccountList().add(account);
        System.out.println("New account created with ID: " + account.getId() +
                " for user: " + user.getLogin());
    }

    // пополнение счета
    public void deposit() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account ID:\n>");
        int id = scanner.nextInt();
        Account account = userService.getAccountById(id);
        System.out.print("Enter amount to deposit:\n>");
        double amount = scanner.nextDouble();
        if (amount < 1.0) {
            throw new IllegalArgumentException("Ошибка: сумма должна быть больше нуля. Вы ввели: " + amount);
        }
        account.setMoneyAmount(account.getMoneyAmount() + amount);
        System.out.println("Amount " + amount + " deposited to account ID: " + account.getId());
    }

    // снятие средств
    public void withdraw() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account ID to withdraw from:\n>");
        int id = scanner.nextInt();
        Account account = userService.getAccountById(id);
        System.out.print("Enter amount to withdraw:\n>");
        double amount = scanner.nextDouble();
        if (amount < 1.0) {
            throw new IllegalArgumentException("Ошибка: сумма должна быть больше нуля. Вы ввели: : " + amount);
        }
        if (amount > account.getMoneyAmount()) {
            throw new IllegalArgumentException("Ошибка: недостаточно средств на счету ID " + account.getId()
                    + ". Доступная сумма: " + account.getMoneyAmount());
        }
        account.setMoneyAmount(account.getMoneyAmount() - amount);
        System.out.println("Amount " + amount + " withdraw to account ID: " + account.getId());
    }
}
package nurmagomedov.dev.banking.services;

import nurmagomedov.dev.banking.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class AccountService {

    private final UserService userService;
    private final double defaultAmount;
    private final double transferCommission;

    public AccountService(
            UserService userService,
            @Value("${account.default-amount}") double defaultAmount,
            @Value("${account.transfer-commission}") double transferCommission
    ) {
        this.userService = userService;
        this.defaultAmount = defaultAmount;
        this.transferCommission = transferCommission;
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
        if (amount <= 0.0) {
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

    // перевод средств
    public void transfer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter source account ID:\n>");
        int sourceId = scanner.nextInt();
        Account sourceAccount = userService.getAccountById(sourceId);
        System.out.print("Enter target account ID:\n>");
        int targetId = scanner.nextInt();
        Account targetAccount = userService.getAccountById(targetId);
        System.out.print("Enter amount to transfer:\n>");
        double amount = scanner.nextDouble();
        if (amount < 1) {
            throw new IllegalArgumentException("Ошибка: сумма должна быть больше нуля. Вы ввели: " + amount);
        }
        if (sourceAccount.getUserId() == targetAccount.getUserId()) {
            if (amount > sourceAccount.getMoneyAmount()) {
                throw new IllegalArgumentException("Ошибка: недостаточно средств на счету ID " + sourceAccount.getId()
                        + ". Доступная сумма: " + sourceAccount.getMoneyAmount());
            }
            sourceAccount.setMoneyAmount(sourceAccount.getMoneyAmount() - amount);
        } else {
            double commission = amount * transferCommission / 100;
            if ((amount + commission) > sourceAccount.getMoneyAmount()) {
                throw new IllegalArgumentException("Ошибка: недостаточно средств на счету ID " + sourceAccount.getId()
                        + ". Доступная сумма: " + sourceAccount.getMoneyAmount() + ". Коммисия: " + commission);
            }
            sourceAccount.setMoneyAmount(sourceAccount.getMoneyAmount() - amount - commission);
        }
        targetAccount.setMoneyAmount(targetAccount.getMoneyAmount() + amount);
        System.out.println("Amount " + amount + " transferred from account ID: " + sourceAccount.getId() +
                " to account ID: " + targetAccount.getId());
    }

    // закрытие счета
    public void closeAccount() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account ID to close:\n>");
        int id = scanner.nextInt();
        Account account = userService.getAccountById(id);
        // находится пользователь, связанный с данным аккаунтом
        User user = userService.getUserById(account.getUserId());
        if (user.getAccountList().size() <= 1) {
            System.out.println("Невозможно закрыть счет: он является единственным у пользователя " +
                    "или введен неверный id аккаунта");
            return;
        } else if (user.getAccountList().size() >= 2 && id == user.getAccountList().get(0).getId()) {
            user.getAccountList().get(1).setMoneyAmount(user.getAccountList().get(1).getMoneyAmount() + account.getMoneyAmount());
            user.getAccountList().remove(account);
            System.out.println("Account with ID " + account.getId() + " has been closed.");
        } else {
            user.getAccountList().get(0).setMoneyAmount(user.getAccountList().get(0).getMoneyAmount() + account.getMoneyAmount());
            user.getAccountList().remove(account);
            System.out.println("Account with ID " + account.getId() + " has been closed.");
        }
    }
}
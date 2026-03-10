package nurmagomedov.dev.banking;

import nurmagomedov.dev.banking.operations.*;
import nurmagomedov.dev.banking.services.*;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class OperationsConsoleListener {

    private final Map<OperationType, Operation> operations;

    public OperationsConsoleListener(List<Operation> operations, UserService userService, AccountService accountService) {
        this.operations = operations.stream()
                .collect(Collectors.toMap(Operation::type, operation -> operation));
    }

    public void listen(UserService userService, AccountService accountService) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("----------------------------------");
            System.out.println("Please enter one of operation type:");
            Iterator<Map.Entry<OperationType, Operation>> iterator = operations.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<OperationType, Operation> entry = iterator.next();
                System.out.println("-" + entry.getKey());
            }
            System.out.print(">");
            String type = scanner.nextLine();
            System.out.println("----------------------------------");
            try {
                switch (type) {
                    case "USER_CREATE":
                        userService.createUser();
                        break;
                    case "SHOW_ALL_USERS":
                        userService.getAllUsers();
                        break;
                    case "ACCOUNT_CREATE":
                        accountService.createAccount();
                        break;
                    case "ACCOUNT_DEPOSIT":
                        accountService.deposit();
                        break;
                    case "ACCOUNT_WITHDRAW":
                        accountService.withdraw();
                        break;
                    case "ACCOUNT_TRANSFER":
                        accountService.transfer();
                        break;
                    case "ACCOUNT_CLOSE":
                        accountService.closeAccount();
                        break;
                    default:
                        System.out.println("Неправильный тип операции. Введите правильный тип.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
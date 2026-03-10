package nurmagomedov.dev.banking.operations;

import org.springframework.stereotype.Component;

@Component
public class AccountDeposit implements Operation {

    @Override
    public OperationType type() {
        return OperationType.ACCOUNT_DEPOSIT;
    }
}

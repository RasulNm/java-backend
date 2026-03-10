package nurmagomedov.dev.banking.operations;

import org.springframework.stereotype.Component;

@Component
public class AccountWithdraw implements Operation {

    @Override
    public OperationType type() {
        return OperationType.ACCOUNT_WITHDRAW;
    }
}

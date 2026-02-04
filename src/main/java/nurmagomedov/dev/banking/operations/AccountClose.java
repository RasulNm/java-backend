package nurmagomedov.dev.banking.operations;

import org.springframework.stereotype.Component;

@Component
public class AccountClose implements Operation {

    @Override
    public OperationType type() {
        return OperationType.ACCOUNT_CLOSE;
    }
}

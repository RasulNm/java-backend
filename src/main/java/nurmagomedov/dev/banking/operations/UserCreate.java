package nurmagomedov.dev.banking.operations;

import org.springframework.stereotype.Component;

@Component
public class UserCreate implements Operation {

    @Override
    public OperationType type() {
        return OperationType.USER_CREATE;
    }
}

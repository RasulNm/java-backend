package nurmagomedov.dev.banking.operations;

import org.springframework.stereotype.Component;

@Component
public class ShowAllUsers implements Operation {

    @Override
    public OperationType type() {
        return OperationType.SHOW_ALL_USERS;
    }
}

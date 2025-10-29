import builder.UserBuilder;
import lombok.extern.slf4j.Slf4j;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class BaseTest {
    protected static List<User> users = new ArrayList<>();

    @BeforeEach
    public void setup(){

        for (int i = 1; i <= 10; i++){
            users.add(UserBuilder.createUser(i));
            log.info("<<<The user number {} is added to the list>>>", i);
        }
    }

    @AfterEach
    public void tearDown(){
        users.clear();
        log.info("<<< The list is cleared >>>");
    }
}

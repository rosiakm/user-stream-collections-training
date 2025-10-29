import com.github.javafaker.Faker;
import lombok.extern.slf4j.Slf4j;
import models.User;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import service.UserService;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class BaseTest {
    static Faker faker = new Faker();
    protected static List<User> usersPositive = new ArrayList<>();
    protected static List<User> usersEmpty = new ArrayList<>();
    protected UserService service;

    @BeforeAll
    public static void setup(){
        log.info("<<< New array list usersPositive has been created >>>");
        log.info("<<<New array list usersEmpty has been created >>>");
        usersPositive.add(new User(1, faker.name().username(), 55, faker.internet().emailAddress()));
        usersPositive.add(new User(2, faker.name().username(), 31, faker.internet().emailAddress()));
        usersPositive.add(new User(3, faker.name().username(), 30, faker.internet().emailAddress()));
        log.info("Users have been added to usersPositive list");

        usersEmpty.add(new User(4, faker.name().username(), 30, faker.internet().emailAddress()));
        usersEmpty.add(new User(5, faker.name().username(), 18, faker.internet().emailAddress()));
        log.info("Users have been added to usersEmpty list");
    }

    @BeforeEach
    public void setupService(){
        service = new UserService();
    }

    @AfterAll
    public static void tearDown(){
        usersPositive.clear();
        usersEmpty.clear();
        log.info("<<< The list is cleared >>>");
    }
}

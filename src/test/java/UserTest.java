import lombok.extern.slf4j.Slf4j;
import models.User;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class UserTest extends BaseTest{

    @Test
    public void filteringUsersByAgePositiveTest(){
        log.info("Running filteringUsersByAgePositiveTest");
        assertFalse(service.filterUsersOver30(usersPositive).isEmpty());
    }

    @Test
    public void filteringUsersByAgeEmptyListTest(){
        log.info("Running filteringUsersByAgeEmptyListTest");
        assertTrue(service.filterUsersOver30(usersEmpty).isEmpty());
    }

    @Test
    public void filteringUsersByAgeNullExceptionMessageTest(){
        log.info("Running filteringUsersByAgeNullExceptionMessageTest");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.filterUsersOver30(null));
        assertEquals("The users list is null", exception.getMessage());
    }

    @Test
    public void findUserByIdPositiveTest(){
        log.info("Running findUserByIdPositiveTest");

        Optional<User> result = service.findUserById(usersPositive,1);

        assertTrue(result.isPresent(),"User with id 1 should be present");
        assertEquals(1, result.get().getId(), "User should have id 1");
    }

    @Test
    public void findUserByIdNegativeTest(){
        log.info("Running findUserByIdNegativeTest");

        Optional<User> result = service.findUserById(usersPositive, 4);
        assertFalse(result.isPresent(), "User with id 4 should not be present");
    }

    @Test
    public void findUserByIdZeroTest(){
        log.info("Running findUserByIdZeroTest");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.findUserById(usersPositive, 0));
        assertEquals("The id number must be positive", exception.getMessage());
    }

    @Test
    public void findUserByIdNegativeIdTest(){
        log.info("Running findUserByIdNegativeIdTest");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.findUserById(usersPositive, -1));
        assertEquals("The id number must be positive", exception.getMessage());
    }

    @Test
    public void findUserByIdNullExceptionTest(){
        log.info("Running findUserByIdNullExceptionTest");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.findUserById(null, 1));
        assertEquals("The users list is null", exception.getMessage());
    }

    @Test
    public void filteringUsersByAgeEdgeCaseTest(){
        log.info("Running filteringUsersByAgeEdgeCaseTest");

        List<User> users = List.of(new User(1, "username", 30, "username@email.com"));
        List<User> result = service.filterUsersOver30(users);

        assertTrue(result.isEmpty(), "User with age 30 should not be on the list");
    }
}

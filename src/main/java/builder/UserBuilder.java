package builder;

import com.github.javafaker.Faker;
import models.User;

public class UserBuilder {
    public static User createUser(int id){
        Faker faker = new Faker();
        return User.builder()
                .id(id)
                .name(faker.name().username())
                .age(faker.number().numberBetween(18, 100))
                .email(faker.internet().emailAddress())
                .build();
    }
}

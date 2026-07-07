package andreasaderi.L2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.Random;

@Getter
@Setter
@ToString
public class Author {
    private long id;
    private String name;
    private String surname;
    private String email;
    private LocalDate dateOfBirth;
    private String avatarUrl;

    public Author(String name, String surname, String email, LocalDate dateOfBirth) {
        Random random = new Random();
        this.id = random.nextInt(0, 10000);
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.avatarUrl = "https://ui-avatars.com/api/?name=" + name + "+" + surname;
    }
}

package andreasaderi.L2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Random;

@Getter
@Setter
@ToString
public class Blog {
    private long id;
    private String category;
    private String title;
    private String coverUrl;
    private String content;
    private int durationMins;

    public Blog(String category, String title, String content, int durationMins) {
        Random random = new Random();
        this.id = random.nextInt(0, 10000);
        this.category = category;
        this.title = title;
        this.coverUrl = "https://piscsum.photos/200/300";
        this.content = content;
        this.durationMins = durationMins;
    }
}

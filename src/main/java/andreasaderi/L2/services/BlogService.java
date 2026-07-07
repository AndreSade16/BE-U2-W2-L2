package andreasaderi.L2.services;

import andreasaderi.L2.entities.Blog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {
    private List<Blog> usersDB = new ArrayList<>();

    public List<Blog> findAll() {
        return usersDB;
    }

}

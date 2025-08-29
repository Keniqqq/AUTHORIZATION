package ru.netology.advice.repository;
import java.util.*;
import org.springframework.stereotype.Repository;
import ru.netology.advice.model.Authorities;

import java.util.Map;

@Repository
public class UserRepository {
    private final Map<String, Map<String, List<Authorities>>> users = new HashMap<>();

    public UserRepository() {
        Map<String, List<Authorities>> credentials = new HashMap<>();
        credentials.put("password", Arrays.asList(Authorities.READ, Authorities.WRITE));
        credentials.put("admin", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE));

        users.put("user", credentials);
        users.put("admin", Map.of("admin",Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE)));
    }
    public List<Authorities> getUserAuthorities(String user, String password) {
        Map<String, List<Authorities>> userCredentials = users.get(user);
        if (userCredentials != null && userCredentials.containsKey(password)) {
            return userCredentials.get(password);
        }
        return List.of();
    }

}

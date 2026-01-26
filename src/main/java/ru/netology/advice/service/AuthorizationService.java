package ru.netology.advice.service;

import org.springframework.stereotype.Service;
import ru.netology.advice.exeption.InvalidGredentials;
import ru.netology.advice.model.Authorities;
import ru.netology.advice.exeption2.UnauthorizedUser;
import ru.netology.advice.repository.UserRepository;
import java.util.*;

@Service
public class AuthorizationService {
    private final UserRepository userRepository;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<Authorities> getAuthorities(String user, String password) {
        if (isEmpty(user) || isEmpty(password)) {
            throw new InvalidGredentials("User name or password is empty");
        }
        List<Authorities> userAuthorities = userRepository.getUserAuthorities(user,password);
        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user);
        }
        return userAuthorities;
    }
    private boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }
    private boolean isEmpty(List<?> list) {
        return list == null || list.isEmpty();
    }

}

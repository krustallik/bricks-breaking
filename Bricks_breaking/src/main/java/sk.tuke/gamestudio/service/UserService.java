package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.User;

public interface UserService {
    void createUser(User user);
    User findUserByLogin(String login);
}
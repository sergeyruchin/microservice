package userapp.service;

import userapp.rest.dto.UserDTO;

public interface UserService {
    UserDTO getUserByLoginAndPassword(String login, String password);
}
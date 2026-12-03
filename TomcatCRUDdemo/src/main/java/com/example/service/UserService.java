
package com.example.service;

import com.example.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class UserService {

    public static Map<Integer, User> userDB = new HashMap<>();

    public static User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public static List<User> getAllUsers() {
        List<User> usersResp = new ArrayList<>();

        for(User user : userDB.values()) {
            usersResp.add(user);
        }
        return usersResp;
    }

    public static User getUserById(Integer id) {
        return userDB.get(id);
    }

    public static User updateUser(Integer id, User userReq) {
        if (!userDB.containsKey(id)) {
            return null;
        }

        userDB.put(id, userReq);
        return userReq;
    }

    public static User deleteUser(Integer id) {
        return userDB.remove(id);
    }
}

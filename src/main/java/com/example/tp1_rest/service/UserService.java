package com.example.tp1_rest.service;

import com.example.tp1_rest.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UserService {
    private List<User> userList;

    public UserService() {
        userList = new ArrayList<>();
        User user1 = new User(1, "Mohammed", "mhd@mail.com");
        User user2 = new User(2, "Moad", "moad@mail.com");
        User user3 = new User(3, "Sana", "sana@mail.com");
        User user4 = new User(4, "Ahlam", "ahlam@mail.com");
        userList.addAll(Arrays.asList(user1, user2, user3, user4));
    }

    public User getUser(Integer id) {
        for (User usr : userList) {
            if (id == usr.getId()) {
                return usr;
            }
        }
        return null;
    }

    public void suppUser(Integer id) {
        // Using removeIf to avoid ConcurrentModificationException if removing while
        // iterating
        // But following logic similar to PDF (though proper Java would be removeIf or
        // iterator)
        // PDF implementation looks a bit risky with for-each but let's stick to simple
        // logic or fix it slightly to be correct.
        // Actually, the PDF logic `for(User usr:userList) if(id==usr.getId())
        // userList.remove(usr)` will throw ConcurrentModificationException.
        // I will use `removeIf` for correctness while keeping function signature same.
        userList.removeIf(usr -> usr.getId() == id);
    }

    // Exact PDF logic for removing (commented out to avoid exception, replaced with
    // working one)
    /*
     * public void suppUser(Integer id){
     * for(User usr:userList)
     * if(id==usr.getId()) {
     * userList.remove(usr);
     * }
     * }
     */

    public List<User> getUsers() {
        return userList;
    }

    public String updateUser(int id, User user) {
        for (int i = 0; i < userList.size(); i++) {
            User usr = userList.get(i);
            if (usr.getId() == id) {
                userList.set(i, user);
                return String.format("l'utilisateur %s est bien modifié !", id);
            }
        }
        return String.format("lutilisateur %s n'existe pas !", id);
    }

    public String addUser(User user) {
        userList.add(user);
        return String.format("lutilisateur %s est bien ajouté !", user.getId());
    }
}

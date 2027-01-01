package com.dao;

import com.enums.Role;
import com.model.Team;

// Interface = only the method names for login and sign up. The code is in AuthDaoImpl
public interface AuthDao {

    Role login(String username, String password);
    void signUp(Team team);
}

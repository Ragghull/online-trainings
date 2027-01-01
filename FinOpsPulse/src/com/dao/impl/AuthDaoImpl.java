package com.dao.impl;
import com.model.Team;
import com.dao.AuthDao;
import com.enums.Role;
import com.repository.AuthRepository;

// Passes login and sign up to the repository
public class AuthDaoImpl implements AuthDao {

    AuthRepository authRepository = new AuthRepository();

    @Override
    public Role login(String username, String password) {
        return authRepository.login(username, password);
    }


    @Override
    public void signUp(Team team) {
        authRepository.signUp(team);
    }
}
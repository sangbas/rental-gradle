package com.sangbas.rental.domain.application;

import com.sangbas.rental.domain.entity.User;

public interface UserUseCase {
    User createUser(String name);
    User findUserById(String id);
}   
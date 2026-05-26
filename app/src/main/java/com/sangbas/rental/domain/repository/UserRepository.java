package com.sangbas.rental.domain.repository;

import com.sangbas.rental.domain.entity.User;

public interface UserRepository {
    void save(User user);
    User findById(String id);
}

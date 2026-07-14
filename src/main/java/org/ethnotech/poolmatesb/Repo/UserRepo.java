package org.ethnotech.poolmatesb.Repo;

import org.ethnotech.poolmatesb.Entiity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity, Long> {

    public UserEntity findByEmail(String email);
}

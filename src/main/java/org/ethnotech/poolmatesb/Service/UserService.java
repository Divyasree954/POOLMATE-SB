package org.ethnotech.poolmatesb.Service;

import org.ethnotech.poolmatesb.Entiity.UserEntity;
import org.ethnotech.poolmatesb.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    public String register(UserEntity user){
        UserEntity existing=repo.findByEmail(user.getEmail());
        if(existing==null && user.getPassword().equals(user.getConfirmPassword())){
            repo.save(user);
            return "user registered successfully";
        }
        else{
            return "user already exists";
        }
    }
    public UserEntity login(UserEntity user){
    UserEntity existing=repo.findByEmail(user.getEmail());
        if(existing!=null && user.getPassword().equals(user.getConfirmPassword()))
        {
                return user;
        }

            return null;


}

}

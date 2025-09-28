package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.SignUpDto;
import com.adnan.BlogApp.DTO.loginDto;
import com.adnan.BlogApp.Entities.UserEntity;
import com.adnan.BlogApp.Repositories.UserRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private HttpSession session;
    @Override
    public boolean signUp(SignUpDto signup) {
        UserEntity entity = new UserEntity();
        BeanUtils.copyProperties(signup,entity);
        userRepo.save(entity);
        return true;
    }

    @Override
    public boolean login(loginDto dto) {
        UserEntity user  = userRepo.findByEmailAndPassword(dto.getEmail(), dto.getPassword());
        if(user != null){
            session.setAttribute("userId",user.getUserId());
            return true;
        }
        return false;
    }

    @Override
    public boolean logout() {
        session.invalidate();
        return true;
    }
}

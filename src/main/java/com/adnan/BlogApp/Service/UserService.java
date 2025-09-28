package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.SignUpDto;
import com.adnan.BlogApp.DTO.loginDto;

public interface UserService {
    public boolean signUp(SignUpDto signup);
    public boolean login(loginDto dto);
    public boolean logout();
}

package com.example.profileDemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev", "default", "staging"})
public class NotificationServiceimpl2 implements NotificationService{

    @Override
    public String send() {
        return "This is a dummy notification!!";
    }
}

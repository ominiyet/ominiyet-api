package com.ominiyet.system.service.auth;

public interface NotifyService {

    void sendOtp(String toPhone, String otp);

    void sendNotification(String toPhone, String message);
}

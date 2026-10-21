package com.ominiyet.system.service.user;

import com.ominiyet.system.dto.request.user.PhoneInviteRequest;
import com.ominiyet.system.dto.request.user.PhoneInviteVerifyRequest;
import com.ominiyet.system.dto.request.user.UserCreateRequest;
import com.ominiyet.system.dto.request.user.UserPasswordResetRequest;
import com.ominiyet.system.dto.request.user.UserRoleUpdateRequest;
import com.ominiyet.system.dto.request.user.UserStatusUpdateRequest;
import com.ominiyet.system.dto.request.user.UserUpdateRequest;
import com.ominiyet.system.dto.response.OtpSentResponse;
import com.ominiyet.system.dto.response.user.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAllUsers(String search, String status, String role);

    UserResponse getUserById(UUID id);

    UserResponse createUser(UserCreateRequest request);

    OtpSentResponse initiatePhoneInvite(PhoneInviteRequest request, String ipAddress);

    UserResponse verifyPhoneInvite(PhoneInviteVerifyRequest request);

    UserResponse updateUser(UUID id, UserUpdateRequest request);

    UserResponse updateUserRoles(UUID id, UserRoleUpdateRequest request);

    UserResponse updateUserPassword(UUID id, UserPasswordResetRequest request);

    UserResponse updateUserStatus(UUID id, UserStatusUpdateRequest request);

    void deleteUser(UUID id);
}

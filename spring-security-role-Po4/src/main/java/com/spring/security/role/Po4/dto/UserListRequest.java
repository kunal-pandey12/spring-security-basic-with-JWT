package com.spring.security.role.Po4.dto;

import lombok.Data;
import java.util.List;

@Data
public class UserListRequest {

    private List<UserRequest> users;
}
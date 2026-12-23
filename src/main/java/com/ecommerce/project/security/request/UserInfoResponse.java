package com.ecommerce.project.security.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserInfoResponse {

    private Long id;
    private String jwtToken;

    public UserInfoResponse(Long id, String username, List<String> roles) {
        this.id = id;
        this.username = username;
        this.roles = roles;
    }

    private String username;
    private List<String> roles;

    public UserInfoResponse(String jwtToken, String username, List<String> roles,Long id) {
        this.jwtToken = jwtToken;
        this.username = username;
        this.roles = roles;
        this.id = id;
    }
}

package com.devtiro.eventticketplatform.web;

import org.springframework.security.oauth2.jwt.Jwt;

import java.util.UUID;

public abstract class BaseController {
    
    protected UUID parseUserId(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }
}
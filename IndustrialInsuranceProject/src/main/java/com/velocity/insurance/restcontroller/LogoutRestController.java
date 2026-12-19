package com.velocity.insurance.restcontroller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.dto.LogoutRequest;
import com.velocity.insurance.dto.LogoutResponse;
import com.velocity.insurance.service.LogoutService;

@RestController
@RequestMapping("/api/v1/auth")

public class LogoutRestController {
	private final LogoutService logoutService;

    public LogoutRestController(LogoutService logoutService) {
        this.logoutService = logoutService;
    }

    @PostMapping("/logout")
    public LogoutResponse logout(@RequestBody LogoutRequest request) {
        return logoutService.logout(request.getToken());
    }

}

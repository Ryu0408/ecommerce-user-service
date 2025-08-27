// ecommerce-user-service/src/main/java/com/ryu/ecommerce/user/web/UserController.java
package com.ryu.ecommerce.user.web;

import com.ryu.ecommerce.user.dto.RegisterRequest;
import com.ryu.ecommerce.user.dto.UserResponse;
import com.ryu.ecommerce.user.service.UserCommandService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserCommandService userCommandService;

    public UserController(UserCommandService userCommandService) {
        this.userCommandService = userCommandService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest req) {
        return userCommandService.register(req);
    }
}

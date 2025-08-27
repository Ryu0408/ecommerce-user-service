// ecommerce-user-service/src/main/java/com/ryu/ecommerce/user/dto/UserResponse.java
package com.ryu.ecommerce.user.dto;

import java.util.UUID;

public record UserResponse(UUID id, String name, String email, String phone) {}

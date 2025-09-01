/*package com.recipe.ingredients.ingredient.client;


import com.recipe.ingredients.ingredient.TokenValidationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(name = "user-service", url = "${application.config.users-url}")
public interface UserFeignClient {

    @PostMapping("/auth/check")
    TokenValidationResponse validateAccessToken(@RequestHeader("Authorization") String jwtToken);
}*/
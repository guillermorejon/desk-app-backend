package com.deskapp.backend.user.infrastructure.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.user.application.usecase.SearchUsersUseCase;
import com.deskapp.backend.user.infrastructure.controller.dto.UserSearchResponse;

@RestController
@RequestMapping("/api/users")
public class UserSearchController {

    private final SearchUsersUseCase searchUsersUseCase;

    public UserSearchController(SearchUsersUseCase searchUsersUseCase) {
        this.searchUsersUseCase = searchUsersUseCase;
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserSearchResponse>> searchUsers(
            @RequestParam String query
    ) {
        List<UserSearchResponse> users = searchUsersUseCase.execute(query);
        return ResponseEntity.ok(users);
    }
}

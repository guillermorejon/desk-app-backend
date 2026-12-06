package com.deskapp.backend.user.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.infrastructure.controller.dto.UserSearchResponse;

@Service
public class SearchUsersUseCase {

    private final UserPort userPort;

    public SearchUsersUseCase(UserPort userPort) {
        this.userPort = userPort;
    }

    public List<UserSearchResponse> execute(String query) {

        if (query == null || query.trim().length() < 2) {
            return List.of();
        }

        List<User> users = userPort.searchByName(query.trim());

        return users.stream()
                .map(user -> new UserSearchResponse(
                        user.getId().toString(),
                        user.getFullName()
                ))
                .toList();
    }
}

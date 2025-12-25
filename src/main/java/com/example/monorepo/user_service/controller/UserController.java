package com.example.monorepo.user_service.controller;

import com.example.common.dtos.ApiResponse;
import com.example.common.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class UserController {
    private final MessageService messageService;

    @GetMapping
    public ApiResponse user(@RequestParam String receiptian) {
        return new ApiResponse(messageService.send(receiptian) + " from User Service");
    }
}
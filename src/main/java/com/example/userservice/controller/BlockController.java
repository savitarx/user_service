package com.example.userservice.controller;

import com.example.userservice.entity.BlockedUser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.userservice.service.BlockService;

import java.util.List;

@RestController
@RequestMapping("/api/block")
@RequiredArgsConstructor
public class BlockController {

    private final BlockService service;

    @PostMapping
    public BlockedUser block(@RequestParam Long userId,
                             @RequestParam Long blockedUserId){
        return service.blockUser(userId, blockedUserId);
    }

    @DeleteMapping
    public void unblock(@RequestParam Long userId,
                        @RequestParam Long blockedUserId){
        service.unblockUser(userId, blockedUserId);
    }

    @GetMapping("/{userId}")
    public List<BlockedUser> list(@PathVariable Long userId){
        return service.getBlockedUsers(userId);
    }
}


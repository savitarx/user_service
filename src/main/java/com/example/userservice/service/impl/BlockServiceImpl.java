package com.example.userservice.service.impl;

import com.example.userservice.entity.BlockedUser;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.userservice.repository.BlockedUserRepository;
import com.example.userservice.service.BlockService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BlockServiceImpl implements BlockService {

    private final BlockedUserRepository repository;

    @Override
    public BlockedUser blockUser(Long userId, Long blockedUserId) {

        if(repository.existsByUserIdAndBlockedUserId(userId, blockedUserId))
            throw new RuntimeException("Already blocked");

        BlockedUser block = new BlockedUser();
        block.setUserId(userId);
        block.setBlockedUserId(blockedUserId);
        block.setBlockedAt(LocalDateTime.now());

        return repository.save(block);
    }

    @Override
    @Transactional
    public void unblockUser(Long userId, Long blockedUserId) {
        repository.deleteByUserIdAndBlockedUserId(userId, blockedUserId);
    }

    @Override
    public List<BlockedUser> getBlockedUsers(Long userId) {
        return repository.findByUserId(userId);
    }
}

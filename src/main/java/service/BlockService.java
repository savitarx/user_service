package service;

import entity.BlockedUser;
import java.util.List;

public interface BlockService {

    BlockedUser blockUser(Long userId, Long blockedUserId);

    void unblockUser(Long userId, Long blockedUserId);

    List<BlockedUser> getBlockedUsers(Long userId);
}

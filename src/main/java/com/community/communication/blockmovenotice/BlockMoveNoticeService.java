package com.community.communication.blockmovenotice;

import com.community.communication.Approved.Block;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BlockMoveNoticeService {

    @Autowired
    private BlockMoveNoticeRepository repo;

    public void createNotice(Block block, String oldAddress) {
        BlockMoveNotice notice = new BlockMoveNotice();
        notice.setBlockId(block.getId());
        notice.setOldAddress(oldAddress);
        notice.setNewAddress(block.getAddress());
        notice.setExpiryDate(LocalDateTime.now().plusDays(3));
        repo.save(notice);
    }

    public List<BlockMoveNotice> getNotices() {
        removeExpired();
        return repo.findAll();
    }

    public void removeExpired() {
        List<BlockMoveNotice> expired = repo.findByExpiryDateBefore(LocalDateTime.now());
        repo.deleteAll(expired);
    }
}

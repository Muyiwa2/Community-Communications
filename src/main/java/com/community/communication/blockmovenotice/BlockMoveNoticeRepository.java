package com.community.communication.blockmovenotice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BlockMoveNoticeRepository extends JpaRepository<BlockMoveNotice, Long> {

    List<BlockMoveNotice> findByExpiryDateBefore(LocalDateTime time);
    List<BlockMoveNotice> findByExpiryDateAfter(LocalDateTime time);
    boolean existsByOldAddressAndExpiryDateAfter(String oldAddress, LocalDateTime time);
}

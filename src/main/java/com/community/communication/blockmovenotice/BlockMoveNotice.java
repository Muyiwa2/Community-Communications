package com.community.communication.blockmovenotice;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;


@Entity
public class BlockMoveNotice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer blockId;
    private String oldAddress;
    private String newAddress;
    private LocalDateTime expiryDate;

    public BlockMoveNotice() {}

    // ----- Getters -----
    public Integer getId() {
        return id;
    }

    public Integer getBlockId() {
        return blockId;
    }

    public String getOldAddress() {
        return oldAddress;
    }

    public String getNewAddress() {
        return newAddress;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    // ----- Setters -----
    public void setBlockId(Integer blockId) {
        this.blockId = blockId;
    }

    public void setOldAddress(String oldAddress) {
        this.oldAddress = oldAddress;
    }

    public void setNewAddress(String newAddress) {
        this.newAddress = newAddress;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }
}

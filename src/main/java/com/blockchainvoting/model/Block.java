package com.blockchainvoting.model;

import java.io.Serializable;

public class Block implements Serializable {
    private int index;
    private String previousHash;
    private String data;
    private String hash;

    public Block(int index, String previousHash, String data, String hash) {
        this.index = index;
        this.previousHash = previousHash;
        this.data = data;
        this.hash = hash;
    }

    public int getIndex() {
        return index;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getData() {
        return data;
    }

    public String getHash() {
        return hash;
    }
}



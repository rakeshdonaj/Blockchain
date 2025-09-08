package com.blockchainvoting.blockchain;

import com.blockchainvoting.model.Block;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Blockchain implements Serializable {
    private List<Block> chain;

    public Blockchain() {
        chain = new ArrayList<>();
        chain.add(createGenesisBlock());
    }

    private Block createGenesisBlock() {
        String hash = BlockUtils.calculateHash(0, "0", "Genesis Block");
        return new Block(0, "0", "Genesis Block", hash);
    }

    public void addBlock(String data) {
        Block lastBlock = chain.get(chain.size() - 1);
        int newIndex = lastBlock.getIndex() + 1;
        String newHash = BlockUtils.calculateHash(newIndex, lastBlock.getHash(), data);
        Block newBlock = new Block(newIndex, lastBlock.getHash(), data, newHash);
        chain.add(newBlock);
    }

    public List<Block> getChain() {
        return chain;
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block current = chain.get(i);
            Block previous = chain.get(i - 1);

            if (!current.getPreviousHash().equals(previous.getHash()))
                return false;

            String recalculatedHash = BlockUtils.calculateHash(
                    current.getIndex(), current.getPreviousHash(), current.getData());
            if (!current.getHash().equals(recalculatedHash))
                return false;
        }
        return true;
    }

    public void saveChain(String filepath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filepath))) {
            oos.writeObject(this);
        }
    }

    public static Blockchain loadChain(String filepath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filepath))) {
            return (Blockchain) ois.readObject();
        }
    }
}



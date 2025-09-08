package com.blockchainvoting;

import com.blockchainvoting.blockchain.Blockchain;
import com.blockchainvoting.model.Block;
import com.blockchainvoting.service.VotingService;

import java.util.List;
import java.util.Scanner;

public class App {
    private static final String DATA_FILE = "data/blockchain.dat";

    public static void main(String[] args) {
        try {
            Blockchain blockchain;
            try {
                blockchain = Blockchain.loadChain(DATA_FILE);
                System.out.println("Blockchain loaded from file.");
            } catch (Exception e) {
                blockchain = new Blockchain();
                System.out.println("New blockchain created.");
            }

            VotingService votingService = new VotingService(blockchain);
            Scanner scanner = new Scanner(System.in);

            System.out.println("\n=== Blockchain Voting System ===");
            System.out.println("Available candidates: Alice, Bob, Charlie");
            System.out.print("Enter Voter ID: ");
            String voterId = scanner.nextLine();

            System.out.print("Choose candidate (Alice/Bob/Charlie): ");
            String candidate = scanner.nextLine();

            votingService.castVote(voterId, candidate);
            System.out.println("Vote cast successfully!");

            blockchain.saveChain(DATA_FILE);
            System.out.println("Blockchain saved.");

            List<Block> chain = blockchain.getChain();
            for (Block block : chain) {
                System.out.println("\nIndex: " + block.getIndex());
                System.out.println("Data: " + block.getData());
                System.out.println("Hash: " + block.getHash());
                System.out.println("Previous Hash: " + block.getPreviousHash());
            }

            System.out.println("\nBlockchain valid: " + blockchain.isChainValid());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



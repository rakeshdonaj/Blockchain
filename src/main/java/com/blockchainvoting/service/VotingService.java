package com.blockchainvoting.service;

import com.blockchainvoting.blockchain.Blockchain;

public class VotingService {
    private Blockchain blockchain;

    public VotingService(Blockchain blockchain) {
        this.blockchain = blockchain;
    }

    public void castVote(String voterId, String candidateName) {
        String voteData = "VoterID: " + voterId + " | Candidate: " + candidateName;
        blockchain.addBlock(voteData);
    }
}



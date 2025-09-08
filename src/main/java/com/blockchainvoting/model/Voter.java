package com.blockchainvoting.model;

import java.io.Serializable;

public class Voter implements Serializable {
    private String voterId;

    public Voter(String voterId) {
        this.voterId = voterId;
    }

    public String getVoterId() {
        return voterId;
    }
}



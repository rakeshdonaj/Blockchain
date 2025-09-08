package com.blockchainvoting.model;

import java.io.Serializable;

public class Candidate implements Serializable {
    private String name;

    public Candidate(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}



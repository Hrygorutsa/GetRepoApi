package com.GitRepo.GitRepoApi.entities;

// Entity representing a Git branch retrieved from GitHub.
public class Branch {

    // Branch name. 
    private final String name;

    // SHA of the latest commit on this branch. 
    private final String lastCommitSha;

    // Creates a new branch entity.
    public Branch(String name, String lastCommitSha) {
        this.name = name; // branch name
        this.lastCommitSha = lastCommitSha; // latest commit SHA
    }

    public String getName() { // Getter for branch name
        return name;
    }

    public String getLastCommitSha() { //Getter for latest commit SHA
        return lastCommitSha;
    }
}

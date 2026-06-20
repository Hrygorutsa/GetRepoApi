package com.GitRepo.GitRepoApi.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

/* DTO representing a Git branch returned to API clients.*/
public class BranchDto {

    private String name; // Branch name

    /* SHA of the most recent commit on this branch. */
    @JsonProperty("lastCommitSha") 
    private String lastCommitSha;

    /* Default constructor required for JSON deserialization.*/
    public BranchDto() {
    }

   
    public BranchDto(String name, String lastCommitSha) { // New branch DTO
        this.name = name; //branch name
        this.lastCommitSha = lastCommitSha; //latest commit SHA
    }

    public String getName() { //Getter for branch name
        return name;
    }

    public String getLastCommitSha() { //Getter for latest commit SHA
        return lastCommitSha;
    }
}

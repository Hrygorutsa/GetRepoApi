package com.GitRepo.GitRepoApi.dtos;

import java.util.List;

// DTO representing a Git repository returned to API clients.
public class RepositoryDto {

    private String name; // Repository name
    private String ownerLogin; // Login of the repository owner
    private List<BranchDto> branches; // list of DTO branches for the repository

    // Default constructor required for JSON deserialization.
    public RepositoryDto() {
    }

    public RepositoryDto(String name, String ownerLogin, List<BranchDto> branches) { // New repository DTO
        this.name = name; // repository name
        this.ownerLogin = ownerLogin; // repository owner's login
        this.branches = branches; // list of branches for this repository
    }

    public String getName() { // Getter for repository name
        return name;
    }

    public String getOwnerLogin() { // Getter for repository owner's login
        return ownerLogin;
    }

    public List<BranchDto> getBranches() { // Getter for list of branch DTOs
        return branches;
    }
}

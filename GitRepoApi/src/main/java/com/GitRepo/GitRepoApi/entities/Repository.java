package com.GitRepo.GitRepoApi.entities;

import java.util.List;

//Entity representing a GitHub repository retrieved from the GitHub API.
public class Repository {

    // Repository name. 
    private final String name;
    //Login of the repository owner.
    private final String ownerLogin;
    // Branches that belong to this repository.
    private final List<Branch> branches;
    // Creates a new repository entity.
    public Repository(String name, String ownerLogin, List<Branch> branches) {
        this.name = name; // repository name
        this.ownerLogin = ownerLogin; // repository owner's login
        this.branches = branches; // list of branches for this repository
    }

    public String getName() { // Getter for repository name
        return name;
    }


    public String getOwnerLogin() { // Getter for owner login
        return ownerLogin;
    }

    public List<Branch> getBranches() { // Getter for branches
        return branches;
    }
}

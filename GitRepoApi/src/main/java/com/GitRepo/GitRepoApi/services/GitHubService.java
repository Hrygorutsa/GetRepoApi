package com.GitRepo.GitRepoApi.services;

import com.GitRepo.GitRepoApi.dtos.BranchDto;
import com.GitRepo.GitRepoApi.dtos.RepositoryDto;
//import com.GitRepo.GitRepoApi.entities.Branch;
import com.GitRepo.GitRepoApi.entities.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// Service layer that converts GitHub entities into response DTOs.
@Service
public class GitHubService {

    private final GitHubClient client;

    // Creates a new GitHub service with injected client dependency.
    public GitHubService(GitHubClient client) {
        this.client = client; 
    }

    //Retrieves and maps all non-fork repositories for a GitHub user.
    public List<RepositoryDto> getUserRepositories(String username) {
        List<Repository> repos = client.fetchNonForkRepositories(username);
        return repos.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Converts a repository entity to a repository DTO.
    private RepositoryDto toDto(Repository r) {
        List<BranchDto> branches = r.getBranches().stream()
                .map(b -> new BranchDto(b.getName(), b.getLastCommitSha()))
                .collect(Collectors.toList());
        return new RepositoryDto(r.getName(), r.getOwnerLogin(), branches);
    }
}

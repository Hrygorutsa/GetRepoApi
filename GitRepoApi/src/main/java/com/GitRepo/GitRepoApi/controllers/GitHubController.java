package com.GitRepo.GitRepoApi.controllers;

import com.GitRepo.GitRepoApi.dtos.RepositoryDto;
import com.GitRepo.GitRepoApi.services.GitHubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// REST controller that exposes GitHub repository endpoints for a user.
// This controller delegates repository retrieval to the {@link GitHubService}
// and returns the result as an HTTP response.

@RestController
@RequestMapping("/users")
public class GitHubController {

    private final GitHubService service;

    public GitHubController(GitHubService service) { //Creates a new controller instance with the GitHub service dependency.
        this.service = service; //service used to fetch repository data
    }

    // Returns non-fork repositories for the requested GitHub username.
    @GetMapping("/{username}/repos")
    public ResponseEntity<List<RepositoryDto>> listRepositories(@PathVariable String username) {
        return ResponseEntity.ok(service.getUserRepositories(username));
    }
}

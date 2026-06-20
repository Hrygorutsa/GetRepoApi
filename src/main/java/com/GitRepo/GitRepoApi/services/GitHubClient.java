package com.GitRepo.GitRepoApi.services;

import com.GitRepo.GitRepoApi.entities.Branch;
import com.GitRepo.GitRepoApi.entities.Repository;
import com.GitRepo.GitRepoApi.exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

// Client component that communicates with the GitHub REST API.
@Component
public class GitHubClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    //Creates a new GitHub API client.
    public GitHubClient(RestTemplate restTemplate, @Value("${github.api.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    // Retrieves repositories for a user and filters out forked repositories.
    public List<Repository> fetchNonForkRepositories(String username) {
        try {
            String url = String.format("%s/users/%s/repos", baseUrl, username);
            GitHubRepo[] repos = restTemplate.getForObject(url, GitHubRepo[].class);
            List<Repository> result = new ArrayList<>();
            if (repos == null) {
                return result;
            }
            for (GitHubRepo r : repos) {
                if (Boolean.TRUE.equals(r.fork)) {
                    continue;
                }
                String owner = r.owner != null ? r.owner.login : null;
                String repoName = r.name;
                List<Branch> branches = fetchBranches(owner, repoName);
                result.add(new Repository(repoName, owner, branches));
            }
            return result;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new NotFoundException("User not found");
            }
            throw e;
        }
    }

    // Fetches branches for a repository and maps them to internal entities.
    private List<Branch> fetchBranches(String owner, String repo) {
        String url = String.format("%s/repos/%s/%s/branches", baseUrl, owner, repo);
        GitHubBranch[] branches = restTemplate.getForObject(url, GitHubBranch[].class);
        List<Branch> result = new ArrayList<>();
        if (branches == null) return result;
        for (GitHubBranch b : branches) {
            String sha = (b.commit != null) ? b.commit.sha : null;
            result.add(new Branch(b.name, sha));
        }
        return result;
    }

    //Minimal internal mapping class for GitHub repository JSON responses.
    static class GitHubRepo {
        public String name;
        public Boolean fork;
        public Owner owner;
    }

    //Minimal internal mapping class for repository owner JSON.
    static class Owner {
        public String login;
    }

    //Minimal internal mapping class for GitHub branch JSON responses.
    static class GitHubBranch {
        public String name;
        public Commit commit;
    }

    //Minimal internal mapping class for GitHub commit JSON responses.
    static class Commit { 
        public String sha;
    }
}

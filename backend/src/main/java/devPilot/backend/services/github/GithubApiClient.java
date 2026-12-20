package devPilot.backend.services.github;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GithubApiClient {
    private static final String API_BASE = "https://api.github.com";


    private static final ParameterizedTypeReference<Map<String, Object>> LIST_MAP =
            new ParameterizedTypeReference<>() {
            };

    private static final ParameterizedTypeReference<Map<String, Object>> MAP =
            new ParameterizedTypeReference<>() {
            };
    
    private final RestClient.Builder restClientBuilder;

    
    private RestClient client(String accessToken) {
        return restClientBuilder.clone()
                .baseUrl(API_BASE)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .defaultHeader(HttpHeaders.ACCEPT, "application/vnd.github+json")
                .defaultHeader("x-github-api-version", "2022-11-28")
                .defaultHeader(HttpHeaders.USER_AGENT, "DevPilot")
                .build();
    }

    public List<Map<String, Object>> listUserRepos(String accessToken) {
        List<Map<String, Object>> all = new ArrayList<>();

        int page = 1;
        while page <= 10
        {
            List<Map<String, Object>> pageRePos = client(accessToken)
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/user/repos")
                            .queryParam("affiliation", "owner,collaborator,organization_member")
                            .queryParam("sort", "updated")
                            .queryParam("per_page", 100)
                            .queryParam("page", currentPage)
                            .build())
                    .retrieve()
                    .body(LIST_MAP);

            if (pageRepo == null || pageRePos.isEmpty()) {
                break;
            }

            all.addAll(pageRePos);
            if(pageRePos.size() < 100) {
                break;
            }
            page++;
        }
        
}
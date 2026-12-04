package group2026.recipe;

import group2026.http.ApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class RecipeHttpClient {

    private final ApiClient apiClient;
    private final RecipeProperties properties;

    public <T> T get(String path, Map<String, List<String>> query, Class<T> type) {
        return apiClient.get(buildUrl(path, query), type);
    }

    private String buildUrl(String path, Map<String, List<String>> query) {
        StringBuilder url = new StringBuilder(properties.apiUrl()).append(path);

        if (query != null && !query.isEmpty()) {
            url.append('?');
            query.forEach((key, values) -> {
                if (values == null) {
                    return;
                }
                for (String value : values) {
                    url.append(key).append('=').append(encode(value)).append('&');
                }
            });
            url.setLength(url.length() - 1);
        }

        return url.toString();
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
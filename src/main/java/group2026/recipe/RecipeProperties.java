package group2026.recipe;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "recipe")
public record RecipeProperties(
        String apiUrl,
        String imageBaseUrl
) {
}
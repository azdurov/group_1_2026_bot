package group2026.recipe;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public final class RecipeResponse {

    private RecipeResponse() {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RecipeList(
            List<Item> items,
            int limit,
            int offset,
            int total
    ) {
        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Item(String ID, String Title) {
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RecipeDetail(
            String title,
            String description,
            String image,
            List<Ingredient> ingredients,
            List<String> steps,
            double kcal,
            int timeMin,
            int cost
    ) {
        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Ingredient(String name, double amount, String unit) {
        }
    }
}
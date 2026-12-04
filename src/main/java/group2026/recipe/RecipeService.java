package group2026.recipe;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeClient recipeClient;

    public Recipe getRecipe() {
        try {
            return recipeClient.getRandomRecipe()
                    .orElseThrow(() -> new RuntimeException("Recipe is empty"));
        } catch (Exception e) {
            log.error("Error getting recipe", e);
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public String formatRecipeMessage(Recipe recipe) {
        if (recipe == null) {
            return "Не доступно";
        }

        StringBuilder sb = new StringBuilder();
        sb
                .append("🍽 ").append(recipe.title()).append("\n")
                .append("⏱ ").append(recipe.timeLabel())
                .append(" 🔥 ").append(recipe.kcalLabel()).append("\n");

        sb.append("<blockquote expandable>🛒 Ингредиенты:\n");
        recipe.ingredients().forEach(i -> sb.append("• ").append(i).append("\n"));
        sb.append("</blockquote>\n");

        sb.append("<blockquote expandable>👨‍🍳 Приготовление\n");
        for (int i = 0; i < recipe.steps().size(); i++) {
            sb.append(i + 1).append(". ").append(recipe.steps().get(i)).append("\n");
        }
        sb.append("</blockquote>");

        return sb.toString();
    }
}

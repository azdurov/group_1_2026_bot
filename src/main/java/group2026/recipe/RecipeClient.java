package group2026.recipe;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Component
@RequiredArgsConstructor
public class RecipeClient {

    private static final String LIMIT_PARAM = "limit";
    private static final String OFFSET_PARAM = "offset";
    private static final String ONE = "1";

    private final RecipeHttpClient httpClient;
    private final RecipeProperties properties;

    public Optional<Recipe> getRandomRecipe() {
        log.debug("Fetching random recipe from racion.app");

        int total = getList(0).total();
        if (total <= 0) {
            return Optional.empty();
        }

        String id = getItemId(ThreadLocalRandom.current().nextInt(total));
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }

        return Optional.of(mapToRecipe(getDetail(id)));
    }

    private RecipeResponse.RecipeList getList(int offset) {
        return httpClient.get(
                "",
                Map.of(
                        LIMIT_PARAM, List.of(ONE),
                        OFFSET_PARAM, List.of(String.valueOf(offset))
                ),
                RecipeResponse.RecipeList.class
        );
    }

    private String getItemId(int offset) {
        RecipeResponse.RecipeList page = getList(offset);
        if (page.items() == null || page.items().isEmpty()) {
            return null;
        }
        return page.items().getFirst().ID();
    }

    private RecipeResponse.RecipeDetail getDetail(String id) {
        return httpClient.get("/" + id, Map.of(), RecipeResponse.RecipeDetail.class);
    }

    private Recipe mapToRecipe(RecipeResponse.RecipeDetail detail) {
        return new Recipe(
                detail.title(),
//                detail.description(),
                properties.imageBaseUrl() + detail.image(),
                detail.timeMin() + " мин",
                Math.round(detail.kcal()) + " ккал",
//                detail.cost() + " ₽",
                formatIngredients(detail.ingredients()),
                detail.steps()
        );
    }

    private List<String> formatIngredients(List<RecipeResponse.RecipeDetail.Ingredient> ingredients) {
        List<String> result = new ArrayList<>();
        if (ingredients == null) {
            return result;
        }
        for (RecipeResponse.RecipeDetail.Ingredient ingredient : ingredients) {
            result.add(ingredient.name() + " — " + formatAmount(ingredient.amount(), ingredient.unit()));
        }
        return result;
    }

    private String formatAmount(double amount, String unit) {
        if (amount == Math.floor(amount)) {
            return (int) amount + " " + unit;
        }
        return amount + " " + unit;
    }
}
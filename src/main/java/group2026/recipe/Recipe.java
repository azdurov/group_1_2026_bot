package group2026.recipe;

import java.util.List;

public record Recipe(
        String title,
//        String description,
        String imageUrl,
        String timeLabel,
        String kcalLabel,
//        String money,
        List<String> ingredients,
        List<String> steps
) {
}
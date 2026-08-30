package com.harshitha.supporttoolkit.model;

import java.util.List;

/**
 * A single FAQ / knowledge-base article. Seeded, in-memory demo data only.
 */
public record KnowledgeArticle(
        String id,
        String title,
        String content,
        List<String> tags
) {
}

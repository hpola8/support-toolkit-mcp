package com.harshitha.supporttoolkit.model;

import java.util.List;

/**
 * Structured response for the searchKnowledgeBase tool. matchCount is
 * included explicitly so an agent can decide, without extra reasoning,
 * whether to fall back to escalateToHuman (see FR9).
 */
public record KnowledgeSearchResult(
        String query,
        int matchCount,
        List<KnowledgeArticle> articles
) {
    public static KnowledgeSearchResult of(String query, List<KnowledgeArticle> articles) {
        return new KnowledgeSearchResult(query, articles.size(), articles);
    }
}

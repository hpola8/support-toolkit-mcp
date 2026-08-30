package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.data.SeedData;
import com.harshitha.supporttoolkit.model.KnowledgeArticle;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class KnowledgeBaseService {

    private final List<KnowledgeArticle> articles;

    public KnowledgeBaseService() {
        this.articles = SeedData.articles();
    }

    /**
     * Simple case-insensitive substring match against title, content, and
     * tags. Intentionally not a real vector-search / RAG pipeline: for a
     * ~10-article demo dataset, keyword matching is honest about what it
     * is and easy for a reviewer to verify by reading the code.
     */
    public List<KnowledgeArticle> search(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }
        String needle = query.toLowerCase(Locale.ROOT).trim();

        return articles.stream()
                .filter(a -> a.title().toLowerCase(Locale.ROOT).contains(needle)
                        || a.content().toLowerCase(Locale.ROOT).contains(needle)
                        || a.tags().stream().anyMatch(t -> t.toLowerCase(Locale.ROOT).contains(needle)))
                .toList();
    }
}

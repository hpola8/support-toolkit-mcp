package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.model.KnowledgeArticle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KnowledgeBaseServiceTest {

    private KnowledgeBaseService knowledgeBaseService;

    @BeforeEach
    void setUp() {
        knowledgeBaseService = new KnowledgeBaseService();
    }

    @Test
    void search_matchesOnTitle() {
        List<KnowledgeArticle> results = knowledgeBaseService.search("return policy");

        assertTrue(results.stream().anyMatch(a -> a.id().equals("KB-02")));
    }

    @Test
    void search_matchesOnTag() {
        List<KnowledgeArticle> results = knowledgeBaseService.search("delay");

        assertTrue(results.stream().anyMatch(a -> a.id().equals("KB-03")));
    }

    @Test
    void search_isCaseInsensitive() {
        List<KnowledgeArticle> results = knowledgeBaseService.search("RETURN");

        assertTrue(results.stream().anyMatch(a -> a.id().equals("KB-02")));
    }

    @Test
    void search_returnsEmptyList_whenNoMatch() {
        List<KnowledgeArticle> results = knowledgeBaseService.search("nonexistent topic xyz");

        assertEquals(0, results.size());
    }

    @Test
    void search_returnsEmptyList_whenQueryIsBlank() {
        assertEquals(0, knowledgeBaseService.search("").size());
        assertEquals(0, knowledgeBaseService.search(null).size());
    }
}

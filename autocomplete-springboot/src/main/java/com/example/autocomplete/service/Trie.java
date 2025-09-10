package com.example.autocomplete.service;

import java.util.*;

import org.springframework.stereotype.Component;

@Component
public class Trie {
    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean isWord;
        Set<String> words = new HashSet<>();
    }

    private final Node root = new Node();

    public void insert(String word) {
        Node node = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            node = node.children.computeIfAbsent(ch, c -> new Node());
        }
        node.isWord = true;
        node.words.add(word);
    }

    public List<String> searchByPrefix(String prefix, int limit) {
        List<String> result = new ArrayList<>();
        Node node = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            node = node.children.get(ch);
            if (node == null) return result;
        }
        dfs(node, result, limit);
        return result;
    }

    private void dfs(Node node, List<String> result, int limit) {
        if (node.isWord) {
            result.addAll(node.words);
        }
        if (limit > 0 && result.size() >= limit) return;
        for (Node child : node.children.values()) {
            dfs(child, result, limit);
            if (limit > 0 && result.size() >= limit) return;
        }
    }
}

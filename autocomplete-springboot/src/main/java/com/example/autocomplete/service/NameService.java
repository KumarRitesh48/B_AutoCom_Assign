package com.example.autocomplete.service;

import com.example.autocomplete.domain.NameEntity;
import com.example.autocomplete.repo.NameRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NameService {
	
    private final NameRepository repo;
    
    private final Trie trie;

    @PostConstruct
    public void init() {
        if (repo.count() == 0) {
            loadFromFile();
        }
        List<String> names = repo.findAll().stream()
                .map(NameEntity::getName)
                .collect(Collectors.toList());
        for (String n : names) {
            trie.insert(n);
        }
    }

	private void loadFromFile() {
		try {
			ClassPathResource res = new ClassPathResource("BoyNames.txt");
			try (BufferedReader br = new BufferedReader(
					new InputStreamReader(res.getInputStream(), StandardCharsets.UTF_8))) {
				String line;
				while ((line = br.readLine()) != null) {
					String name = line.trim();
					NameEntity entity = NameEntity.builder().name(name).build();
					if (!name.isEmpty())
						repo.save(entity);
				}
			}
		} catch (Exception e) {
			throw new RuntimeException("Error loading BoyNames.txt", e);
		}
	}

    public List<String> autocomplete(String prefix, Integer limit) {
        int lim = (limit == null) ? 0 : limit;
        return trie.searchByPrefix(prefix == null ? "" : prefix, lim);
    }
}

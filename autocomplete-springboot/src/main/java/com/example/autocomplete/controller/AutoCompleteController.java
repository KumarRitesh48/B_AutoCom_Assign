package com.example.autocomplete.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.autocomplete.service.NameService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AutoCompleteController {

	private final NameService service;

	@GetMapping("/auto-complete")
	public ResponseEntity<List<String>> autocomplete(@RequestParam String prefix,
			@RequestParam(required = false) Integer limit) {
		return ResponseEntity.ok(service.autocomplete(prefix, limit));
	}
}

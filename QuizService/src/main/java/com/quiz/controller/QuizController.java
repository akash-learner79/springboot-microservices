package com.quiz.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.entities.Quiz;
import com.quiz.service.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	private QuizService service;

	public QuizController(QuizService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public Quiz create(@RequestBody Quiz quiz)
	{
		return service.add(quiz);
		
	}
	
	@GetMapping
	public List<Quiz> get(){
		return service.get();
	}

	
	@GetMapping("/{id}")
	public Quiz getOne(@PathVariable("id") Long id)
	{
		return  service.get(id);
		
	}
}

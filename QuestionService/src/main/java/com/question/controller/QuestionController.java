package com.question.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.question.entities.Question;
import com.question.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {

	private QuestionService service;

	public QuestionController(QuestionService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public Question create(@RequestBody Question question)
	{
		return service.create(question);
		
	}
	
	@GetMapping
	public List<Question> getAll(){
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public Question getOne(@PathVariable Long id)
	{
		return service.getOne(id);
	}
	
	@GetMapping("/quiz/{quizId}")
	public List<Question>getQuestionsOfQuiz(@PathVariable("quizId") Long quizId)
	{
		return service.getQuestionsOfQuiz(quizId);
	}
}

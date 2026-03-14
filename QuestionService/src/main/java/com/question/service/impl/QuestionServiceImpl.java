package com.question.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.question.entities.Question;
import com.question.repository.QuestionRepository;
import com.question.service.QuestionService;

@Service
public class QuestionServiceImpl implements  QuestionService{

	private QuestionRepository repo;
	
	
	
	public QuestionServiceImpl(QuestionRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public Question create(Question question) {
		// TODO Auto-generated method stub
		return repo.save(question);
	}

	@Override
	public List<Question> getAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Question getOne(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(()->new RuntimeException("Question not found"));
	}
    @Override
	public List<Question> getQuestionsOfQuiz(Long quizId) {
		// TODO Auto-generated method stub
		return repo.findByQuizId(quizId);
	}

}

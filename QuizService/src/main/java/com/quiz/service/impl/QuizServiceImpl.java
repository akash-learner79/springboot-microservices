package com.quiz.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.quiz.entities.Quiz;
import com.quiz.repository.Quizrepository;
import com.quiz.service.QuestionClient;
import com.quiz.service.QuizService;

@Service
public class QuizServiceImpl implements QuizService {

	private Quizrepository repo;

	private QuestionClient questionClient;

	/*
	 * public QuizServiceImpl(Quizrepository repo) { super(); this.repo = repo; }
	 */
	public QuizServiceImpl(Quizrepository repo, QuestionClient questionClient) {
		super();
		this.repo = repo;
		this.questionClient = questionClient;
	}

	@Override
	public Quiz add(Quiz quiz) {
		// TODO Auto-generated method stub
		return repo.save(quiz);
	}

	@Override
	public List<Quiz> get() {
		List<Quiz> allQuiz = repo.findAll();

		List<Quiz> newQuizList = allQuiz.stream().map(quiz -> {
			quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
			return quiz;
		}).collect(Collectors.toList());

		return newQuizList;
	}

	@Override
	public Quiz get(Long id) {
		Quiz quiz = repo.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
		quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
		return quiz;
	}

}

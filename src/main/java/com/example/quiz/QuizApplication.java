package com.example.quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.quiz.entity.Quiz;
import com.example.quiz.service.QuizService;

@SpringBootApplication
public class QuizApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizApplication.class, args)
		.getBean(QuizApplication.class).execute();
	}
	@Autowired
	QuizService service;
	//QuizRepository repository;
	
	private void execute() {
		//setup();
		//showList();
		//showOne();
		//updateQuiz();
		//deleteQuiz();
		//doQuiz();
	}
	
	private void setup() {
			System.out.println("--- 登録処理開始 ---");
			Quiz quiz1 = new Quiz(null, "Java」はオブジェクト指向言語である。", true, "登録太郎");
			Quiz quiz2 = new Quiz(null, "「Spring Data」はデータアクセスに対する"+ "機能を提供する。", true, "登録太郎");
			Quiz quiz3 = new Quiz(null, "プログラムが沢山配置されているサーバーの"+ "ことを「ライブラリ」という。", false, "登録太郎");
			Quiz quiz4 = new Quiz(null, "「@Component」はインスタンス生成アノテーション"+ "である。", true, "登録太郎");
			Quiz quiz5 = new Quiz(null, "「Spring MVC」が実装している「デザインパターン」で"+ "「すべてのリクエストを1つのコントローラで受け取るパターン」は"+ "「フロントコントローラ・パターン」である。", false, "登録太郎");
			List<Quiz> quizList = new ArrayList<>();
			Collections.addAll(quizList, quiz1, quiz2, quiz3, quiz4, quiz5);
			for (Quiz quiz : quizList) {
				service.insertQuiz(quiz);
			}
			System.out.println("--- 登録処理完了 ---");
		
		/*
		Quiz quiz1 = new Quiz(null, "「Spring」はフレームワークですか？",true,"登録太郎");
		quiz1 = repository.save(quiz1);
		System.out.println("登録したデータは、" + quiz1 + "です。");
		Quiz quiz2 = new Quiz(null, "Spring MVCはバッチ処理機能を提供しますか？", false, "登録太郎");
		quiz2 = repository.save(quiz2);
		System.out.println("登録したデータは、" + quiz2 + "です。");
		*/
	}
	
	
	private void showList() {
	    System.out.println("--- 全件取得開始 ---");
	    Iterable<Quiz> quizzes = service.selectAll();
	    for (Quiz quiz : quizzes) {
	        System.out.println(quiz);
	    }
	    System.out.println("--- 全件取得完了 ---");
	}
	
	private void showOne() {
		System.out.println("--- 1件取得開始 ---");
		Optional<Quiz> quizOpt = service.selectOneById(1);
		if (quizOpt.isPresent()) {
			 System.out.println(quizOpt.get());
			    } else {
			         System.out.println("該当する問題が存在しません・・・");
			     }
			    System.out.println("--- 1件取得完了 ---");
			 }
	
	private void updateQuiz() {
		System.out.println("--- 更新処理開始 ---");
	    
	    Quiz quiz1 = new Quiz(1, "スプリングはフレームワークですか？", true, "変更タロウ");
	   
	    /*
	    quiz1 = repository.save(quiz1); 
	    System.out.println("更新したデータは、" + quiz1 + "です。");
	    */
	    service.updateQuiz(quiz1);
	    System.out.println("--- 更新処理完了 ---");
	}
	
	private void deleteQuiz() {
		System.out.println("--- 削除処理開始 ---");
	    service.deleteQuizById(2);
	    System.out.println("--- 削除処理完了 ---");
	}
	
	private void doQuiz() {
		System.out.println("--- クイズ1件取得開始 ---");
		Optional<Quiz> quizOpt = service.selectOneRandomQuiz();
		if (quizOpt.isPresent()) {
			System.out.println(quizOpt.get());
		} else {
			System.out.println("該当する問題が存在しません・・・");
		}
		System.out.println("--- クイズ1件取得完了 ---");
		// 解答を実施
		Boolean myAnswer = false;
		Integer id = quizOpt.get().getId();
		if (service.checkQuiz(id, myAnswer)) {
			System.out.println("正解です！");
		} else {
			System.out.println("不正解です・・・");
		}
	}
}

package com.example.quiz_1141121;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.quiz_1141121.dao.QuizDao;

@SpringBootTest
public class InsertTest {

	@Autowired
	private QuizDao quizDao;
	
	@Test
	public void addTest() {
        quizDao.insert("運動習慣", "了解國人運動習慣", LocalDate.of(2026, 02, 10), LocalDate.of(2026, 03, 11), false);
        }
}

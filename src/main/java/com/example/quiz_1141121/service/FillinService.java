package com.example.quiz_1141121.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.example.quiz_1141121.constants.ReplyMessage;
import com.example.quiz_1141121.constants.Type;
import com.example.quiz_1141121.dao.FillinDao;
import com.example.quiz_1141121.req.AnswerVo;
import com.example.quiz_1141121.req.FillinReq;
import com.example.quiz_1141121.req.RegisterReq;
import com.example.quiz_1141121.res.BasicRes;
import com.example.quiz_1141121.res.GetFeedbackUserRes;

@Service
public class FillinService {

	@Autowired
	private FillinDao fillinDao;

	public BasicRes Fillin;

	public BasicRes Fillin(FillinReq Req) {
		BasicRes res = checkParms(Req);
		if(res != null) {
			return res;
		}
		
		/*新增資料:把 FillinReq 的內容轉換成 Fillin*/
		try {
		for(AnswerVo Vo : Req.getAnswervo()) {
			fillinDo.insert(Req.getQuizId(),Vo.getQuestion().getQuestionId(),Req.getEmail(),Vo.getAnswer());
		}
		}catch(Exception e) {
			throw e;
		}
		return new BasicRes(ReplyMessage.SUCCESS.getCode(), //
				ReplyMessage.SUCCESS.getMessage());
	}

	public BasicRes checkParms(FillinReq req) {
		if (req.getQuizId() <= 0) {
			return new BasicRes(ReplyMessage.QUIZ_ID_ERROR.getCode(), //
					ReplyMessage.QUIZ_ID_ERROR.getMessage());
		}
		if (!StringUtils.hasText(req.getEmail())) {
			return new BasicRes(ReplyMessage.USER_EMAIL_ERROR.getCode(), //
					ReplyMessage.USER_EMAIL_ERROR.getMessage());
		}
		if (!StringUtils.hasText(req.getName())) {
			return new BasicRes(ReplyMessage.USER_NAME_ERROR.getCode(), //
					ReplyMessage.USER_NAME_ERROR.getMessage());
		}
		if (req.getAge() < 18) {
			return new BasicRes(ReplyMessage.USER_AGE_ERROR.getCode(), //
					ReplyMessage.USER_AGE_ERROR.getMessage());
		}
		for(AnswerVo vo : req.getAnswervo()) {
			if(vo.getQuestion().isRequired()){
				if(vo.getNumber() <= 0 || !StringUtils.hasText(vo.getAnswer())) {
					return new BasicRes(ReplyMessage.ANSWER_REQUIRED.getCode(), //
							ReplyMessage.ANSWER_REQUIRED.getMessage());
				}
			}
			
			
			
			if(StringUtils.hasText(vo.getAnswer())){
				
			}
		}
		return null;
	}
	
	public GetFeedbackUserRes getAllFillinUsers(int quizId) {
		if(quizId <= 0) {
			return new GetFeedbackUserRes(ReplyMessage.QUIZ_ID_ERROR.getCode(), //
					ReplyMessage.QUIZ_ID_ERROR.getMessage());
		}
		
		return null;
	}
	
}

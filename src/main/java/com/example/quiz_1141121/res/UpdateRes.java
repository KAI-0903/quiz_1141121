package com.example.quiz_1141121.res;


/*單純只是匹配 update 的方法而創建的 class ，也可以直接用 CreateRes*/
public class UpdateRes extends CreateRes{

	public UpdateRes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UpdateRes(int code, String message, int questionid) {
		super(code, message, questionid);
		// TODO Auto-generated constructor stub
	}

	public UpdateRes(int code, String message) {
		super(code, message);
		// TODO Auto-generated constructor stub
	}

}

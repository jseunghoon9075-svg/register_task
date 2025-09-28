package com.app.register;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Result;
import com.app.register.controller.JoinFrontController;

public class RegisterFrontController extends HttpServlet {
	 
//	회원가입
//	아이디 중복체크
//	로그인
//	비밀번호
//	이메일 인증번호전송
//	회원정보 수정
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Result result = null;
		String target = req.getRequestURI().replace(req.getContextPath() + "/", "").split("\\.")[0];
		
		System.out.println(target);
		
		if(target.equals("join")) {
			result = new JoinFrontController().execute(req, resp);
		}else if(target.equals("join-ok")) {
			
		}else if(target.equals("login")) {
			
		}else if(target.equals("find-id")) {
			
		}else if(target.equals("find-id-ok")) {
			
		}else if(target.equals("find-password")) {
			
		}else if(target.equals("find-password-ok")) {
			
		}else if(target.equals("update")) {
			
		}else if(target.equals("update-ok")) {
			
		}else {
			
		}
		
		if(result != null) {
			if(result.isRedirect()) {
				resp.sendRedirect(result.getPath());
			}else {
				req.getRequestDispatcher(result.getPath()).forward(req, resp);
			}
		}
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}

}

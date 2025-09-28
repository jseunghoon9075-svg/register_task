<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
</head>
<body>
	<form action="/register_task/join-ok.register" method="get">
		<div>
			<div>
				<span>아이디</span>
				<input name="userNickName" placeholder="아이디를 입력하세요"/>
			</div>
			<div>
				<span>비밀번호</span>
				<input name="userPassword" type="password" placeholder="비밀번호를 입력하세요"/>
			</div>
			<div>
				<span>비밀번호 확인</span>
				<input name="userPassword" type="password" placeholder="비밀번호를 입력하세요"/>
			</div>
			<div>
				<span>핸드폰 번호</span>
				<input name="userPhone" placeholder="핸드폰 번호를 입력하세요"/>
			</div>
			<div>
				<span>이메일</span>
				<input name="userEmail" placeholder="이메일을 입력하세요"/>
			</div>
		</div>
		<button>회원가입</button>
		<button>취소</button>
	</form>
</body>
</html>
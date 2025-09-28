package com.app.vo;

import java.util.Objects;

public class RegisterVO {
	private Long id;
	private String userNickName;
	private String userPassword;
	private String userName;
	private int userAge;
	private String userPhone;
	private String userEmail;
	
	public RegisterVO() {;}

	public RegisterVO(Long id, String userNickName, String userPassword, String userName, int userAge, String userPhone,
			String userEmail) {
		this.id = id;
		this.userNickName = userNickName;
		this.userPassword = userPassword;
		this.userName = userName;
		this.userAge = userAge;
		this.userPhone = userPhone;
		this.userEmail = userEmail;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserNickName() {
		return userNickName;
	}

	public void setUserNickName(String userNickName) {
		this.userNickName = userNickName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getUserAge() {
		return userAge;
	}

	public void setUserAge(int userAge) {
		this.userAge = userAge;
	}

	public String getUserPhone() {
		return userPhone;
	}

	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	@Override
	public String toString() {
		return "RegisterVO [id=" + id + ", userNickName=" + userNickName + ", userPassword=" + userPassword
				+ ", userName=" + userName + ", userAge=" + userAge + ", userPhone=" + userPhone + ", userEmail="
				+ userEmail + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RegisterVO other = (RegisterVO) obj;
		return Objects.equals(id, other.id);
	}

	
	
	
}

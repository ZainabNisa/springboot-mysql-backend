package com.zainabnisa.springbootproject.model;

public class User {
	private Long id;
	  public User(Long id, String userName, String email) {
		super();
		this.id = id;
		this.name = userName;
		this.email = email;
	}
	  private String name;
	  private String email;
  public long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserName() {
		return name;
	}
	public void setUserName(String userName) {
		name = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
  
}

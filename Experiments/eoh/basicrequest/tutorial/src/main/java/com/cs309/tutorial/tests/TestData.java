package com.cs309.tutorial.tests;

public class TestData {
	
	private String firstName;

	private String lastName;

	private String age;

	private String phoneNumber;
	
	public TestData() {}
	
	public TestData(String firstName, String lastName, String age, String phoneNumber) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.phoneNumber = phoneNumber;
	}

	public String getFullName() {
		return firstName + " " + lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName){
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName){
		this.lastName = lastName;
	}

	public String getAge() {
		return age;
	}
	public void setAge(String age){
		this.age = age;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
}

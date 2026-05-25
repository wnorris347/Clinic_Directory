package com.cs309.tutorial.tests;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PathVariable;

import java.lang.reflect.Array;
import java.util.ArrayList;

@RestController
public class TestController {

	ArrayList<TestData> userList = new ArrayList<>();

	@GetMapping("/getAll") //EOH
	public @ResponseBody ArrayList<TestData> getUserList() {
		return userList;
	}
	@GetMapping("/get/{firstName}") //EOH
	public @ResponseBody TestData getUser(@PathVariable String firstName){
		TestData user = new TestData();
		for (int i = 0; i < userList.size(); i++){
			if (userList.get(i).getFirstName().equals(firstName)){
				user = userList.get(i);
				break;
			}
		}
		return user;
	}
	@PostMapping("/post1") //EOH
	public @ResponseBody String createUser1(@RequestParam String firstName, @RequestParam String lastName, @RequestParam String age, @RequestParam String phoneNumber) {
		TestData user = new TestData(firstName, lastName, age, phoneNumber);
		userList.add(user);
		return "New Person " + user.getFullName() + " has been added to the list";
	}
	@PostMapping("/post2") //EOH
	public @ResponseBody String createUser2(@RequestBody TestData user) {
		userList.add(user);
		return "New Person " + user.getFullName() + " has been added to the list";
	}
	@DeleteMapping("/delete/{firstName}/{lastName}") //EOH
	public @ResponseBody ArrayList<TestData> deleteUser(@PathVariable String firstName, @PathVariable String lastName) {
		boolean found = false;
		for (int i = 0; i < userList.size(); i++){
			if (userList.get(i).getFirstName().equals(firstName) && userList.get(i).getLastName().equals(lastName)){
				found = true;
				userList.remove(i);
				break;
			}
		}
		if (!found){
			System.out.println("No such person on the list");
		}
		return userList;
	}
	
	@PutMapping("/update/{firstName}/{lastName}") //EOH
	public @ResponseBody TestData updateUser(@PathVariable String firstName, @PathVariable String lastName, @RequestBody TestData user) {
		boolean found = false;
		int i;
		for (i = 0; i < userList.size(); i++){
			if (userList.get(i).getFirstName().equals(firstName) && userList.get(i).getLastName().equals(lastName)){
				found = true;
				userList.set(i, user);
				break;
			}
		}
		if (!found){
			System.out.println("No such person on the list");
			return null;
		}
		else {
			return userList.get(i);
		}
	}
	@PostMapping("/postTest2")
	public String postTest2(@RequestBody TestData testData) {
		//TODO
		return String.format("Hello, %s! You sent a post request with a requestbody!", testData.getFullName());
	}
	@PostMapping("/postTest1")
	public String postTest1(@RequestParam(value = "username", defaultValue = "World") String message) {
		//TODO
		return String.format("Hello, %s! You sent a post request with a parameter!", message);
	}
	@GetMapping("/getTest")
	public String getTest(@RequestParam(value = "username", defaultValue = "World") String message) {
		return String.format("Hello, %s! You sent a get request with a parameter!", message);
	}
}

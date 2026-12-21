package com.rays.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import com.rays.dto.UserDTO;
import com.rays.service.UserService;

@Component("testUser")
public class TestUserService {

	@Autowired
	private UserService userservice;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		//test.testAdd();
		
		//test.testUpdate();
		
		//test.testDelete();
	}

	public void testAdd() {

		UserDTO dto = new UserDTO();
		dto.setId(7);
		dto.setFirstName("Loki");
		dto.setLastName("Thor Brother");
		dto.setLogin("lokikkk@gmail.com");
		dto.setPassword("Loki@123");

		userservice.add(dto);

	}

	public void testUpdate() {
		
		UserDTO dto = new UserDTO();
		dto.setFirstName("Loki");
		dto.setLastName("Odin");
		dto.setLogin("loki@gmail.com");
		dto.setPassword("Loki@123");
		dto.setId(6);
		
		userservice.update(dto);

	}

	public void testDelete() {
		
		userservice.delete(7);
	}

}

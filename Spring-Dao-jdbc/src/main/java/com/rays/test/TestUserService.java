package com.rays.test;

import java.util.Iterator;
import java.util.List;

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
		
		 // test.testFindByPk();
		  
		 // test.testFindByLogin();
		
		 //  test.testAuthenticate();
		  
		  test.testSearch();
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
	
	public void testFindByPk() {
		
		UserDTO dto = userservice.findbyPk(6);
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
		
	}
	
	public void testFindByLogin() {
		
		UserDTO dto = userservice.findbyLogin("thor@gmail.com");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}
	
	public void testAuthenticate() {
		
		UserDTO dto = userservice.authenticate("hema@gmail.com", "Hema@123");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}
	
	public void testSearch() {
		
		 UserDTO dto = new UserDTO();

	    List<UserDTO> list = userservice.search(dto, 1, 5);

	    Iterator<UserDTO> it = list.iterator();

		 while (it.hasNext()) {

		  UserDTO user = it.next();

		  System.out.println(user.getId());
		  System.out.println(user.getFirstName());
		  System.out.println(user.getLastName());
		  System.out.println(user.getLogin());
		  System.out.println(user.getPassword());
		  System.out.println("----------------------");
		    }
	}
}

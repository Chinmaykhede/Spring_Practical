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
	private UserService userService;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		// test.testAdd();

//		 test.testUpdate();

//		 test.testDelete();

//		 test.testFindByPk();

//		 test.testFindBylogin();

//		test.testAuthenticate();
		 
//		 test.testSearch();
	}

	private void testAdd() {

		UserDTO dto = new UserDTO();

		dto.setFirstName("Bhanu");
		dto.setLastName("Joshi");
		dto.setLogin("bhanu@gmail.com");
		dto.setPassword("bhanu123");

		userService.add(dto);
	}

	private void testUpdate() {

		UserDTO dto = new UserDTO();
		dto.setFirstName("Bhanu");
		dto.setLastName("Joshi");
		dto.setLogin("bhanu@gmail.com");
		dto.setPassword("bhanu123");
		dto.setId(5);
		userService.update(dto);
	}

	private void testDelete() {

		userService.delete(5);

	}

	private void testFindByPk() {

		UserDTO dto = userService.findByPk(4);
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	private void testFindBylogin() {

		UserDTO dto = userService.findBylogin("shivam@gmail.com");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	private void testAuthenticate() {

		UserDTO dto = userService.Authenticate("garv@gmail.com", "garv123");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	private void testSearch() {

		UserDTO dto = new UserDTO();

		List<UserDTO> list = userService.search(dto, 1, 5);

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

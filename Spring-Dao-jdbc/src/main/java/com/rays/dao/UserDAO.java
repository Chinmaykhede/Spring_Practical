package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rays.dto.UserDTO;
import com.rays.mapper.UserMapper;

@Repository
public class UserDAO {

	private JdbcTemplate jdbcTemplare;

	private DataSource datasource;

	@Autowired
	public void setDataSource(DataSource datasource) {
		this.datasource = datasource;
		jdbcTemplare = new JdbcTemplate(datasource);

	}
	

	public int add(UserDTO dto) {

		String sql = "insert into st_user values(?, ?, ?, ?, ?)";

		int i = jdbcTemplare.update(sql, dto.getId(), dto.getFirstName(), dto.getLastName(), dto.getLogin(),
				dto.getPassword());

		System.out.println("Record inserted row affected: " + i);

		return dto.getId();
	}
	

	public void update(UserDTO dto) {

		String sql = "update st_user set first_name = ? , last_name = ? , login = ? , password = ? where id = ?";

		int i = jdbcTemplare.update(sql, dto.getFirstName(), dto.getLastName(), dto.getLogin(), dto.getPassword(),
				dto.getId());

		System.out.println("Record updated row affected: " + i);
	}
	

	public void delete(int id) {

		String sql = "delete from st_user where id=?";

		int i = jdbcTemplare.update(sql, id);

		System.out.println("Record delete row affected: " + i);
	}
	
	public UserDTO findbyPk(int id) {
		
		String sql = "select * from st_user where id = ?";
		
		Object[] param = {id};
		
		UserDTO dto = jdbcTemplare.queryForObject(sql, param, new UserMapper());
		
		return dto;
	}
	
	public UserDTO findbyLogin(String login) {
		
		String sql = "select * from st_user where login = ?";
		
		Object[] param = {login};
		
		UserDTO dto = jdbcTemplare.queryForObject(sql, param, new UserMapper());
		
		return dto;
	}
	
	public UserDTO authenticate(String login, String password) {
		
		String sql = "select * from st_user where login = ? AND password = ?";
		
		Object[] param = {login, password};
		
		UserDTO dto = jdbcTemplare.queryForObject(sql, param, new UserMapper());
		
		return dto;
	}
	
	public List<UserDTO> search(UserDTO dto , int pageNo, int pageSize){
		
		List<UserDTO> list = new ArrayList<UserDTO>();
		
		StringBuffer sql = new StringBuffer("select * from st_user where 1=1");
		
		if(dto != null) {
			if(dto.getId()>0) {
				sql.append(" and id = " + dto.getId());
			}
			if(dto.getFirstName() != null && dto.getFirstName().length()>0) {
				sql.append(" and first_name like '" + dto.getFirstName() + "'%");	
			}
			if(dto.getLastName() != null && dto.getLastName().length()>0) {
				sql.append(" and last_name like '" + dto.getLastName() + "'%");	
			}
			if(dto.getLogin() != null && dto.getLogin().length()>0) {
				sql.append(" and login like '" + dto.getLogin() + "'%");	
			}
			if(dto.getPassword() != null && dto.getPassword().length()>0) {
				sql.append(" and password like '" + dto.getPassword() + "'%");	
			}
			
		}
		
		if(pageSize > 0 ) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);	
		}
		
		list = jdbcTemplare.query(sql.toString(), new UserMapper());
		
		return list;
	}
}

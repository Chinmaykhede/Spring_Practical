package com.rays.dao;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rays.dto.UserDTO;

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
}

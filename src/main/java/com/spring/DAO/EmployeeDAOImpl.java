package com.spring.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

	EmployeeDAOImpl() {

	}

	@Autowired
	private JdbcTemplate jdbcTemplate;
	private int employeeListSize=0;

	@Override
	public List<Employee> getEmployeeList() {
		String sql = "select * from Permanent_Employee";
		List<Employee> employeeList = jdbcTemplate.query(sql, new RowMapper<Employee>()

		{

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				int id = rs.getInt("id");
				String firstName = rs.getString("first_name");
				String lastName = rs.getString("last_name");

				Employee employee = new Employee(id, firstName, lastName);
				return employee;
			}

		});
		return employeeList;
	}

	@Override
	public Employee getEmployeeById(int id) {
		String sql = "select * from Permanent_Employee WHERE id=?";
		Employee employeeToReturn = jdbcTemplate.queryForObject(sql, new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				int id = rs.getInt("id");
				String firstName = rs.getString("first_name");
				String lastName = rs.getString("last_name");
				Employee employee = new Employee(id, firstName, lastName);
				return employee;
			}
		}, id);
		return employeeToReturn;

	}

	@Override
	public Employee addEmployee(Employee employee) {
		String updatesql = "INSERT INTO Permanent_Employee VALUES(?,?,?)";
		int sqlret = jdbcTemplate.update(updatesql, employee.getId(), employee.getFirst_name(),
				employee.getLast_name());

		if (sqlret > 0)
			return employee;
		else
			return new Employee();

	}

	@Override
	public void deleteEmployeeByID(int id) {
		String deletesql="DELETE FROM Permanent_Employee WHERE ID=?";
		jdbcTemplate.update(deletesql,id);
		
	}

	@Override
	public EmployeeWithoutID updateEmployee(int id,EmployeeWithoutID toBeUpdatedEmp) {
		String updatesql="UPDATE Permanent_Employee SET first_name=?,last_name=? WHERE id=? ";
		Object[] arr= {toBeUpdatedEmp.getFirst_name(),toBeUpdatedEmp.getLast_name(),id};
		jdbcTemplate.update(updatesql,arr);
		return toBeUpdatedEmp;
	}

	@Override
	public int getEmployeeSize() {
		String sqltogetsize="SELECT COUNT(id) from Permanent_Employee";
		Integer employeeListSize = jdbcTemplate.queryForObject(sqltogetsize,Integer.class);
		return employeeListSize;
	}

	
}

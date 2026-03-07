package com.capgemini.hibernate.controller;

import java.time.LocalDate;
import java.util.List;

import com.capgemini.hibernate.dao.EmployeeDao;
import com.capgemini.hibernate.entity.Address;
import com.capgemini.hibernate.entity.Employee;

public class EmployeeController {

	public static void main(String[] args) {

		EmployeeDao dao = new EmployeeDao();

		// 1. Save employee with address

		Employee emp = new Employee();
		emp.setEmployeeName("Andy");
		emp.setEmail("andy@gmail.com");
		emp.setPassword("12345");
		emp.setGender("Male");
		emp.setSalary(20000);
		emp.setPhone(9876543210L);
		emp.setDateOfBirth(LocalDate.of(2000, 5, 10));

		Address addr = new Address();
		addr.setStreet("MG Road");
		addr.setCity("Bangalore");
		addr.setState("Karnataka");
		addr.setCountry("India");
		addr.setPincode(560001);

		emp.setAddress(addr);
		addr.setEmployee(emp);

		System.out.println(dao.saveEmployee(emp));

		// 2. Fetch employee with address

		Employee fetched = dao.getEmployeeById(1);

		System.out.println("Employee Details:");
		System.out.println(fetched);

		System.out.println("Employee Address:");
		System.out.println(fetched.getAddress());

		// 3. Update employee salary + address city

		Employee updateEmp = dao.getEmployeeById(1);

		updateEmp.setSalary(30000);

		Address updateAddress = updateEmp.getAddress();
		updateAddress.setCity("Hyderabad");

		System.out.println(dao.updateEmployee(updateEmp));

		// 4. Delete employee (cascade test)

		System.out.println(dao.deleteEmployee(1));

		// jpql queries execution

		List<Employee> employees = dao.getEmployeesWithSalaryGreaterThan15000();
		employees.forEach(System.out::println);

		List<Employee> employees1 = dao.getEmployeesByCity("Kolkata");

		for (Employee e : employees1) {
			System.out.println(e);
		}

		List<Employee> employees2 = dao.getEmployeesBornAfter(LocalDate.of(2000, 1, 1));

		employees2.forEach(System.out::println);

		List<Object[]> result = dao.countEmployeesInEachCity();

		for(Object[] row : result){

		    String city = (String) row[0];
		    Long count = (Long) row[1];

		    System.out.println(city + " : " + count);
		}
	}
}
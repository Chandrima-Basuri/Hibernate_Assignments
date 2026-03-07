package com.capgemini.hibernate.dao;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import com.capgemini.hibernate.entity.Employee;

public class EmployeeDao {

	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("PU01");
	EntityManager entityManager = entityManagerFactory.createEntityManager();

	// Insert Employee with Address
	public String saveEmployee(Employee employee) {

		EntityTransaction transaction = entityManager.getTransaction();

		transaction.begin();

		entityManager.persist(employee);

		transaction.commit();

		return "Employee details saved successfully";
	}

	// Insert multiple employees
	public String saveAllEmployee(List<Employee> employee) {

		EntityTransaction transaction = entityManager.getTransaction();

		if (employee.size() == 0)
			return "No employee record found";

		transaction.begin();

		for (Employee emp : employee) {
			entityManager.persist(emp);
		}

		transaction.commit();

		return "Multiple employee data saved successfully";
	}

	// Fetch all employees
	public List<Employee> getAllEmployee() {

		String jpqlQuery = "select x from Employee x";

		TypedQuery<Employee> query = entityManager.createQuery(jpqlQuery, Employee.class);

		List<Employee> resultList = query.getResultList();

		return resultList;
	}

	// Fetch employee by id
	public Employee getEmployeeById(int employeeId) {

		Employee emp = entityManager.find(Employee.class, employeeId);

		return emp;
	}

	// Update employee
	public String updateEmployee(Employee employee) {

		EntityTransaction transaction = entityManager.getTransaction();

		transaction.begin();

		entityManager.merge(employee);

		transaction.commit();

		return "Employee updated successfully";
	}

	// Delete employee by id
	public String deleteEmployee(int employeeId) {

		EntityTransaction transaction = entityManager.getTransaction();

		Employee emp = entityManager.find(Employee.class, employeeId);

		if (emp == null) {
			return "Employee not found";
		}

		transaction.begin();

		entityManager.remove(emp);

		transaction.commit();

		return "Employee deleted successfully";
	}
	
	public List<Employee> getEmployeesWithSalaryGreaterThan15000(){

	    String jpql = "SELECT e FROM Employee e WHERE e.salary > 15000";

	    TypedQuery<Employee> query =
	            entityManager.createQuery(jpql, Employee.class);

	    return query.getResultList();
	}
	
	public List<Object[]> countEmployeesInEachCity(){

	    String jpql =
	            "SELECT e.address.city, COUNT(e) " +
	            "FROM Employee e " +
	            "GROUP BY e.address.city";

	    return entityManager.createQuery(jpql).getResultList();
	}
	
	public List<Employee> getEmployeesBornAfter(LocalDate date){

	    String jpql = "SELECT e FROM Employee e WHERE e.dateOfBirth > :date";

	    TypedQuery<Employee> query =
	            entityManager.createQuery(jpql, Employee.class);

	    query.setParameter("date", date);

	    return query.getResultList();
	}
	
	public List<Employee> getEmployeesByCity(String city){

	    String jpql = "SELECT e FROM Employee e WHERE e.address.city = :city";

	    TypedQuery<Employee> query =
	            entityManager.createQuery(jpql, Employee.class);

	    query.setParameter("city", city);

	    return query.getResultList();
	}
}
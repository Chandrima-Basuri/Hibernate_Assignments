package com.capgemini.hibernate.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.capgemini.hibernate.entity.Address;
import com.capgemini.hibernate.entity.Employee;

public class AddressDao {

	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("PU01");
	EntityManager entityManager = entityManagerFactory.createEntityManager();

	// Insert address for an employee
	public String saveAddress(int employeeId, Address address) {

		Employee employee = entityManager.find(Employee.class, employeeId);

		if (employee == null) {
			return "Employee not found";
		}

		EntityTransaction transaction = entityManager.getTransaction();

		transaction.begin();

		address.setEmployee(employee);
		employee.setAddress(address);

		entityManager.persist(address);

		transaction.commit();

		return "Address saved successfully";
	}

	// Fetch address by id
	public Address getAddressById(int addressId) {

		Address address = entityManager.find(Address.class, addressId);

		return address;
	}

	// Update address
	public String updateAddress(Address address) {

		EntityTransaction transaction = entityManager.getTransaction();

		transaction.begin();

		entityManager.merge(address);

		transaction.commit();

		return "Address updated successfully";
	}

	// Delete address
	public String deleteAddress(int addressId) {

		Address address = entityManager.find(Address.class, addressId);

		if (address == null) {
			return "Address not found";
		}

		EntityTransaction transaction = entityManager.getTransaction();

		transaction.begin();

		entityManager.remove(address);

		transaction.commit();

		return "Address deleted successfully";
	}
}
package com.capgemini.hibernate.entity;

import java.time.LocalDate;
import java.util.Objects;

import javax.persistence.*;
import javax.persistence.GenerationType;

@Entity
@Table(name = "employee")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "employee_id", nullable = false, unique = true)
	private int employeeId;
	@Column(name = "employee_name")
	private String employeeName;
	@Column(name = "email", unique = true)
	private String email;
	@Column(name = "password")
	private String password;
	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;
	@Column(name = "gender")
	private String gender;
	@Column(name = "salary")
	private double salary;
	@Column(name = "phone")
	private long phone;
	@OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
	private Address address; // address will be ownership table and employee is inverse table...considered as
								// foreign key column

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int employeeId, String employeeName, String email, String password, LocalDate dateOfBirth,
			String gender, double salary, long phone, Address address) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.email = email;
		this.password = password;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.salary = salary;
		this.phone = phone;
		this.address = address;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public double getSalary() {
		return salary;
	}

	public long getPhone() {
		return phone;
	}

	public Address getAddress() {
		return address;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}


	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public int hashCode() {
		return Objects.hash(salary, dateOfBirth, email, employeeId, employeeName, gender, password, phone);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary)
				&& Objects.equals(dateOfBirth, other.dateOfBirth) && Objects.equals(email, other.email)
				&& employeeId == other.employeeId && Objects.equals(employeeName, other.employeeName)
				&& Objects.equals(gender, other.gender) && Objects.equals(password, other.password)
				&& phone == other.phone;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", email=" + email
				+ ", password=" + password + ", dateOfBirth=" + dateOfBirth + ", gender=" + gender + ", Salary="
				+ salary + ", phone=" + phone + "]";
	}

	public void setSalary(double salary) {
		if (salary <= 0)
			throw new IllegalArgumentException("Salary must be greater than 0");
		this.salary = salary;
	}

	public void setPhone(long phone) {
		if (String.valueOf(phone).length() != 10)
			throw new IllegalArgumentException("Phone must contain exactly 10 digits");
		this.phone = phone;
	}
}

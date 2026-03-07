package com.capgemini.hibernate.entity;

import java.util.Objects;

import javax.persistence.*;

@Entity
@Table(name = "address")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "address_id", nullable = false, unique = true)
	private int addressId;
	@Column(name = "street")
	private String street;
	@Column(name = "pincode")
	private int pincode;
	@Column(name = "city")
	private String city;
	@Column(name = "state")
	private String state;
	@Column(name = "country")
	private String country;
	@OneToOne(fetch = FetchType.EAGER) // not mentioning cascadeAll because deleting address doesn't mean delete the
										// entire employee detail.
	@JoinColumn(name = "employee_id")
	private Employee employee;

	public int getAddressId() {
		return addressId;
	}

	public String getStreet() {
		return street;
	}

	public int getPincode() {
		return pincode;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public String getCountry() {
		return country;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Address [addressId=" + addressId + ", street=" + street + ", pincode=" + pincode + ", city=" + city
				+ ", state=" + state + ", country=" + country + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(addressId, city, country, pincode, state, street);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Address other = (Address) obj;
		return addressId == other.addressId && Objects.equals(city, other.city)
				&& Objects.equals(country, other.country) && pincode == other.pincode
				&& Objects.equals(state, other.state) && Objects.equals(street, other.street);
	}

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(int addressId, String street, int pincode, String city, String state, String country,
			Employee employee) {
		super();
		this.addressId = addressId;
		this.street = street;
		this.pincode = pincode;
		this.city = city;
		this.state = state;
		this.country = country;
		this.employee = employee;
	}

	public void setPincode(int pincode) {
		if (String.valueOf(pincode).length() != 6)
			throw new IllegalArgumentException("Pincode must contain 6 digits");
		this.pincode = pincode;
	}
}

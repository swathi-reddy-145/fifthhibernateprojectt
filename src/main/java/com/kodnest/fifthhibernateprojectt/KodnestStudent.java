package com.kodnest.fifthhibernateprojectt;



import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "kodneststudent")
public class KodnestStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String name;
    String email;
    String phone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    public KodnestStudent() {}

    public KodnestStudent(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // getters, setters, toString...


   public int getId() {
	return id;
   }
   public void setId(int id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public String getPhone() {
	return phone;
   }
   public void setPhone(String phone) {
	this.phone = phone;
   }
   public Address getAddress() {
	return address;
   }
   public void setAddress1(Address address) {
	this.address = address;
   }
   @Override
   public String toString() {
	return "KodnestStudent [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", address="
			+ address + "]";
   }
   @Override
   public int hashCode() {
	return Objects.hash(address, email, id, name, phone);
   }
   @Override
   public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	KodnestStudent other = (KodnestStudent) obj;
	return Objects.equals(address, other.address) && Objects.equals(email, other.email) && id == other.id
			&& Objects.equals(name, other.name) && Objects.equals(phone, other.phone);
   }
   
   
   
   
}
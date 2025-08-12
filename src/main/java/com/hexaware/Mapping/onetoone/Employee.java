package com.hexaware.Mapping.onetoone;

import javax.persistence.CascadeType;
import javax.persistence.*;

@Entity
public class Employee {
	
 @Id
 private int eid;
private String ename;
 private double salary;
 @OneToOne(cascade= CascadeType.ALL, fetch=FetchType.LAZY)
 @JoinColumn(name="aid")
 private Address address;
 
 public Employee(int eid, String ename, double salary) {
	super();
	this.eid = eid;
	this.ename = ename;
	this.salary = salary;
}
 public Employee() {}
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public Employee(int eid, String ename, double salary, Address address) {
	super();
	this.eid = eid;
	this.ename = ename;
	this.salary = salary;
	this.address = address;
}
@Override
public String toString() {
	return "Employee [eid=" + eid + ", ename=" + ename + ", salary=" + salary + ", address=" + address + "]";
}
public Address getAddress() {
	// TODO Auto-generated method stub
	return address;
}
public void setAddress(Address address) {
	this.address = address;
}

 
 
}


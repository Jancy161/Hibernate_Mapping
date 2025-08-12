package com.hexaware.Mapping.onetoone;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Address {
	@Id
private int eid;
private String city;

public Address() {}

public Address(int eid, String city) {
	super();
	this.eid = eid;
	this.city = city;
}

public int getEid() {
	return eid;
}

public void setEid(int eid) {
	this.eid = eid;
}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
}

@Override
public String toString() {
	return "Address [eid=" + eid + ", city=" + city + "]";
}



}


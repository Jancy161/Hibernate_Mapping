package com.hexaware.Mapping.onetomanyUni;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
	public class Student {

		@Id
		private int sId;
		private String sName;
		private String dept;
		
		
		public int getsId() {
			return sId;
		}
		public void setsId(int sId) {
			this.sId = sId;
		}
		public String getsName() {
			return sName;
		}
		public void setsName(String sName) {
			this.sName = sName;
		}
		public String getDept() {
			return dept;
		}
		public void setDept(String dept) {
			this.dept = dept;
		}

		
}

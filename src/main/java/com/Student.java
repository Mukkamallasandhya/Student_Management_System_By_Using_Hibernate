package com;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Student_Details")
public class Student {
@Id
@Column(name="student_id")
private int stu_id;
@Column(name="student_name")
private String stu_name;
@Column(name="student_address")
private String stu_address;
@Column(name="student_course")
private String stu_course;
@Column(name="student_mobile_number")
private long stu_mobile_num;
public Student() {}
public Student(int stu_id, String stu_name, String stu_address, String stu_course, long stu_mobile_num) {
	super();
	this.stu_id = stu_id;
	this.stu_name = stu_name;
	this.stu_address = stu_address;
	this.stu_course = stu_course;
	this.stu_mobile_num = stu_mobile_num;
}
public int getStu_id() {
	return stu_id;
}
public void setStu_id(int stu_id) {
	this.stu_id = stu_id;
}
public String getStu_name() {
	return stu_name;
}
public void setStu_name(String stu_name) {
	this.stu_name = stu_name;
}
public String getStu_address() {
	return stu_address;
}
public void setStu_address(String stu_address) {
	this.stu_address = stu_address;
}
public String getStu_course() {
	return stu_course;
}
public void setStu_course(String stu_course) {
	this.stu_course = stu_course;
}
public long getStu_mobile_num() {
	return stu_mobile_num;
}
public void setStu_mobile_num(long stu_mobile_num) {
	this.stu_mobile_num = stu_mobile_num;
}
@Override
public String toString() {
	return "Student [stu_id=" + stu_id + ", stu_name=" + stu_name + ", stu_address=" + stu_address + ", stu_course="
			+ stu_course + ", stu_mobile_num=" + stu_mobile_num + "]";
}


}

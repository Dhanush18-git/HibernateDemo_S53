package HibernateDemo.HIbernateDemo_S53;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity //entity annotation converts java class to table
@Table(name="Employee_S53") //Table name will be Employee_S53
public class Employee {
@Id  // Id annotation indicates the primary key.
int regno;
String fname,lname;
public int getRegno() {
	return regno;
}
public void setRegno(int regno) {
	this.regno = regno;
}
public String getFname() {
	return fname;
}
public void setFname(String fname) {
	this.fname = fname;
}
public String getLname() {
	return lname;
}
public void setLname(String lname) {
	this.lname = lname;
}

}

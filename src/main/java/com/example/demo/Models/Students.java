package com.example.demo.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Students {

	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	
	private String Studentname;
	
	private String Clas;
	
	private String Section;
	
	private String Email;
	
	private String Password;
	
	private String Fathername;
	
	private String Mothername;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getStudentname() {
		return Studentname;
	}

	public void setStudentname(String studentname) {
		Studentname = studentname;
	}

	public String getClas() {
		return Clas;
	}

	public void setClas(String clas) {
		Clas = clas;
	}

	public String getSection() {
		return Section;
	}

	public void setSection(String section) {
		Section = section;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getFathername() {
		return Fathername;
	}

	public void setFathername(String fathername) {
		Fathername = fathername;
	}

	public String getMothername() {
		return Mothername;
	}

	public void setMothername(String mothername) {
		Mothername = mothername;
	}

	public Students(long id, String studentname, String clas, String section, String email, String password,
			String fathername, String mothername) {
		super();
		this.id = id;
		Studentname = studentname;
		Clas = clas;
		Section = section;
		Email = email;
		Password = password;
		Fathername = fathername;
		Mothername = mothername;
	}

	public Students() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}

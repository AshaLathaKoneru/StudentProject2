package com.example.demo.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Data
@Entity
public class Marks {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	private long id;
	
	private int English;
	
	private int Hindi;
	
	private int Telugu;
	
	private int Maths;
	
	private int Science;
	
	private int Social;
	
	private double Totalmarks;
	
	private int Percentage;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getEnglish() {
		return English;
	}

	public void setEnglish(int english) {
		English = english;
	}

	public int getHindi() {
		return Hindi;
	}

	public void setHindi(int hindi) {
		Hindi = hindi;
	}

	public int getTelugu() {
		return Telugu;
	}

	public void setTelugu(int telugu) {
		Telugu = telugu;
	}

	public int getMaths() {
		return Maths;
	}

	public void setMaths(int maths) {
		Maths = maths;
	}

	public int getScience() {
		return Science;
	}

	public void setScience(int science) {
		Science = science;
	}

	public int getSocial() {
		return Social;
	}

	public void setSocial(int social) {
		Social = social;
	}

	public double getTotalmarks() {
		return Totalmarks;
	}

	public void setTotalmarks(double totalmarks) {
		Totalmarks = totalmarks;
	}

	public int getPercentage() {
		return Percentage;
	}

	public void setPercentage(int percentage) {
		Percentage = percentage;
	}

	public Marks(long id, int english, int hindi, int telugu, int maths, int science, int social, double totalmarks,
			int percentage) {
		super();
		this.id = id;
		English = english;
		Hindi = hindi;
		Telugu = telugu;
		Maths = maths;
		Science = science;
		Social = social;
		Totalmarks = totalmarks;
		Percentage = percentage;
	}

	public Marks() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}

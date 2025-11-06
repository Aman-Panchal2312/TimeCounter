package com.example.CountDown.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CountDown {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="name")
	private String name;
	
	@Column(name="target_date_time")
	private LocalDateTime targetDateTime;

	public CountDown() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CountDown(int id, String name, LocalDateTime targetDateTime) {
		super();
		this.id = id;
		this.name = name;
		this.targetDateTime = targetDateTime;
	}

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

	public LocalDateTime getTargetDateTime() {
		return targetDateTime;
	}

	public void setTargetDateTime(LocalDateTime targetDateTime) {
		this.targetDateTime = targetDateTime;
	}
	

	
}

package com.example.CountDown.Service;

import java.util.List;
import java.util.Optional;

import com.example.CountDown.Entity.CountDown;

public interface CountDownService {

	public CountDown createTimer(CountDown countdown);
	
	public List<CountDown> getAllTImers();
	
	public Optional<CountDown> getTimerById(int id);
	
	public CountDown updateTimer(int id,CountDown countdown);
	
	public void deleteTimer(int id);
	
	public void validate(CountDown countdown);

	CountDown resetTimer(int id);
	
	
}

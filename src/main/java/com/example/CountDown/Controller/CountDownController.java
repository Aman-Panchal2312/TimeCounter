package com.example.CountDown.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.CountDown.Entity.CountDown;
import com.example.CountDown.Service.CountDownService;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class CountDownController {
	
	@Autowired
	CountDownService countDownService;
	
	@PostMapping
	public ResponseEntity<?> createTimer(@RequestBody CountDown countdown){
		
		return ResponseEntity.ok(countDownService.createTimer(countdown));
	}
	
	@GetMapping
	@PostMapping
	public ResponseEntity<?> getTimer(){
		return ResponseEntity.ok(countDownService.getAllTImers());
	}
	
	@PutMapping("/id")
	public ResponseEntity<?> updatetimer(@RequestParam int id ,@RequestBody CountDown countdown){
		return ResponseEntity.ok(countDownService.updateTimer(id , countdown));
	}
	
	@DeleteExchange("/id")
	public ResponseEntity<?> deleteTimer(@RequestParam int id ){
		countDownService.deleteTimer(id);
		return ResponseEntity.ok("Timer deleted");
	}
	
	
	    @PutMapping("/reset")
	    public ResponseEntity<CountDown> resetTimer(@RequestParam int id) {
	        CountDown updatedTimer = countDownService.resetTimer(id);
	        return ResponseEntity.ok(updatedTimer);
	    }
}

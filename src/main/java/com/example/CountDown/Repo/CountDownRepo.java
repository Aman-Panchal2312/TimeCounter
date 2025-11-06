package com.example.CountDown.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CountDown.Entity.CountDown;

@Repository
public interface CountDownRepo extends JpaRepository<CountDown, Integer> {


}

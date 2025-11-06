package com.example.CountDown.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CountDown.Entity.CountDown;
import com.example.CountDown.Repo.CountDownRepo;

@Service
public class CountDownServiceImpl implements CountDownService {

    @Autowired
    CountDownRepo countDownRepo;

    private static final ZoneId ZONE_ID = ZoneId.systemDefault(); // e.g. Asia/Kolkata

    @Override
    public CountDown createTimer(CountDown countdown) {
        System.out.println("Received from frontend: " + countdown.getTargetDateTime());

        validate(countdown);


        ZonedDateTime localTime = countdown.getTargetDateTime()
                .atZone(java.time.ZoneOffset.UTC)
                .withZoneSameInstant(ZONE_ID);
        countdown.setTargetDateTime(localTime.toLocalDateTime());

        countDownRepo.deleteAll(); 
        return countDownRepo.save(countdown);
    }

    @Override
    public List<CountDown> getAllTImers() {
        List<CountDown> timers = countDownRepo.findAll();

        // Ensure we return in local time zone
        timers.forEach(timer -> {
            if (timer.getTargetDateTime() != null) {
                ZonedDateTime localTime = timer.getTargetDateTime()
                        .atZone(java.time.ZoneOffset.UTC)
                        .withZoneSameInstant(ZONE_ID);
                timer.setTargetDateTime(localTime.toLocalDateTime());
            }
        });
        return timers;
    }

    @Override
    public Optional<CountDown> getTimerById(int id) {
        return countDownRepo.findById(id);
    }

    @Override
    public CountDown updateTimer(int id, CountDown countdown) {
        validate(countdown);

        CountDown existing = countDownRepo.findById(id).orElseThrow();

       
        ZonedDateTime localTime = countdown.getTargetDateTime()
                .atZone(java.time.ZoneOffset.UTC)
                .withZoneSameInstant(ZONE_ID);

        existing.setName(countdown.getName());
        existing.setTargetDateTime(localTime.toLocalDateTime());

        return countDownRepo.save(existing);
    }

    @Override
    public CountDown resetTimer(int id) {
        return countDownRepo.findById(id).map(countdown -> {
            countdown.setTargetDateTime(countdown.getTargetDateTime());
            return countDownRepo.save(countdown);
        }).orElseThrow(() -> new RuntimeException("Timer not found with id: " + id));
    }

    @Override
    public void deleteTimer(int id) {
        countDownRepo.deleteById(id);
    }

    @Override
    public void validate(CountDown countdown) {
        if (countdown.getName() == null || countdown.getName().trim().isEmpty()) {
            throw new RuntimeException("Invalid name");
        }

  
        ZonedDateTime target = countdown.getTargetDateTime()
                .atZone(java.time.ZoneOffset.UTC)
                .withZoneSameInstant(ZONE_ID);

        if (!target.isAfter(ZonedDateTime.now(ZONE_ID))) {
            throw new RuntimeException("Date and time must be in the future (later than current time)");
        }
    }
}

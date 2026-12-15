package org.example.cover_service.cover;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class CoverController {

    private static final Logger logger = LoggerFactory.getLogger(CoverController.class);
    private final AtomicLong delayMs = new AtomicLong(0);

    @GetMapping("/covers/{bookId}")
    public CoverResponse getCover(@PathVariable int bookId) throws InterruptedException{
        long delay = delayMs.get();
        if(delay > 0){
            logger.info("Simulating slowness: sleeping {} ms for book {}", delay, bookId);
            Thread.sleep(delay);
        }

        return new CoverResponse(bookId, "http//covers.example.com/books/" + bookId);
    }

    @PutMapping("/admin/delay")
    public String setDelay(@RequestParam long ms){
        delayMs.set(ms);
        logger.info("Set delay ms to {}", delayMs.get());

        return "delay is now " + delayMs.get() + "ms";
    }
}

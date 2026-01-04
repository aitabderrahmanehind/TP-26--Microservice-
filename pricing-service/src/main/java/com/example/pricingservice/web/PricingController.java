package com.example.pricingservice.web;

import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Contrôleur simulé pour le service de tarification.
 */
@RestController
@RequestMapping("/api/prices")
public class PricingController {

    private static final Logger log = LoggerFactory.getLogger(PricingController.class);

    @GetMapping("/{bookId}")
    public double price(@PathVariable long bookId, @RequestParam(name = "fail", defaultValue = "false") boolean fail) {
        log.info("Calcul du prix pour le livre ID: {}", bookId);

        // Simulation panne forcée
        if (fail)
            throw new IllegalStateException("Pricing down (forced)");

        // Simulation instabilité (30% d'échec)
        if (ThreadLocalRandom.current().nextInt(100) < 30) {
            log.error("Échec simulé pour le livre ID: {}", bookId);
            throw new IllegalStateException("Random failure - Service Unstable");
        }

        return 50.0 + (bookId % 10) * 5.0;
    }
}

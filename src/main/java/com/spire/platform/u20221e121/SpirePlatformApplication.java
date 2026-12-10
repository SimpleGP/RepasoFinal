package com.spire.platform.u20221e121;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Starts the Spire constellation management API and enables JPA auditing.
 *
 * @author u20221e121
 */
@SpringBootApplication
@EnableJpaAuditing
public class SpirePlatformApplication {

    /** Creates the SpirePlatformApplication base component. */
    public SpirePlatformApplication() {
    }


    /**
     * Starts the Spring application context and embedded web server.
     *
     * @param args application command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(SpirePlatformApplication.class, args);
    }
}

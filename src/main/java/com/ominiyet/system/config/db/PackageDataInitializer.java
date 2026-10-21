package com.ominiyet.system.config.db;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(20)
@Slf4j
public class PackageDataInitializer implements CommandLineRunner {

    @Override
    public void run(String... args) {
        log.info("PackageDataInitializer: Dummy tour package and category seeding disabled. Preserving clean database state.");
    }
}

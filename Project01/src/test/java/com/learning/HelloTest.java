package com.learning;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class HelloTest {

    private static final Logger logger = LoggerFactory.getLogger(HelloTest.class);

    @Test
    public void testHello() {
        logger.info("Running testHello...");
        Hello hello = new Hello();
        assertNotNull(hello, "Hello object should not be null");
        logger.info("testHello finished successfully.");
    }
}
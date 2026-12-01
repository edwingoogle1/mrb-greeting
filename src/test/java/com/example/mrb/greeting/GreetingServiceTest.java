package com.example.mrb.greeting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GreetingServiceTest {
    private final GreetingService service = new GreetingService();

    @Test
    void greetsByName() {
        assertEquals("Hello, Edwin!", service.greet("edwin"));
    }

    @Test
    void greetsWorldWhenBlank() {
        assertEquals("Hello, World!", service.greet(" "));
    }
}

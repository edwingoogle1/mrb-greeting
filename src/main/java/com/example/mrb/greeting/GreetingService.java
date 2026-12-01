package com.example.mrb.greeting;

import com.example.mrb.common.TextUtils;

/** Builds greetings. Uses mrb-common, which comes in as a released Maven artifact. */
public class GreetingService {
    public String greet(String name) {
        String who = TextUtils.capitalize(name);
        return who.isEmpty() ? "Hello, World!" : "Hello, " + who + "!";
    }
}

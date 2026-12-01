package com.example.mrb.greeting;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Exposes the version of mrb-greeting that is actually on the classpath. */
public final class GreetingInfo {
    private GreetingInfo() {}

    public static String version() {
        try (InputStream in = GreetingInfo.class.getResourceAsStream("version.properties")) {
            Properties p = new Properties();
            if (in != null) p.load(in);
            return p.getProperty("version", "unknown");
        } catch (IOException e) {
            return "unknown";
        }
    }
}

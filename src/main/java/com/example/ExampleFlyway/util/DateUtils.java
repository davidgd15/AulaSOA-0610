package com.example.ExampleFlyway.util;

import java.time.LocalDateTime;

public class DateUtils {
    public static boolean periodoValido(LocalDateTime ini, LocalDateTime fim) {
        return ini != null && fim != null && fim.isAfter(ini);
    }
}

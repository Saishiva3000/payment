package com.paymentmethod.utils;

import java.time.*;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;

public class DateTime {
    public static String datetime(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
        String datetime = now.format(formatter);
        return datetime;

    }
    public static String date() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy");
        String datetime = now.format(formatter);
        return datetime;

    }
    public static Timestamp dateTimestamp(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ssSSS");
        return Timestamp.valueOf(LocalDateTime.now());
    }
}

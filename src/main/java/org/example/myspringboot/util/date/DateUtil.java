package org.example.myspringboot.util.date;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    /**
     * =获取当前时间
     * @return
     */
    public static String getCurrentTimeStr() {
        LocalDateTime now = LocalDateTime.now();
        return now.format(FORMATTER);

    }

}

package Rdates.test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class LocalDateTimeTest01 {
    public static void main(String[] args) {
        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDate localDate = LocalDate.of(2022, Month.NOVEMBER, 6);
        LocalDate localDate1 = LocalDate.parse("2022-08-01");
        LocalTime localTime = LocalTime.parse("09:45:00");
        System.out.println(localDateTime.getDayOfYear());
        System.out.println(localDate1);
    }
}

package uz.pdp.workingWithTime.timeApi;

import java.time.*;

public class DurationExample {
    public static void main(String[] args) {
        LocalDateTime time = LocalDateTime
                .of(2026, 07, 21, 00, 00, 00);
        LocalDateTime now = LocalDateTime.now();
        System.out.println(Duration.between(time, now).getSeconds());
    }
}

class PeriodExample {
    public static void main(String[] args) {
        LocalDate localDate = LocalDate.of(2025, 01, 21);
        LocalDate now = LocalDate.now();
        System.out.println(Period.between(now, localDate));
    }
}

class AdditionalTypes{
    public static void main(String[] args) {
        for (DayOfWeek value : DayOfWeek.values()) {
            System.out.println(value);
        }
    }
}

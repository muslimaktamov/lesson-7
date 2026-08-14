package uz.pdp.workingWithTime.timeApi;

import java.time.LocalDate;
import java.time.ZoneId;

public class LocalDateExample {
    public static void main(String[] args) {
        LocalDate localDate1 = LocalDate.now(ZoneId.of("Asia/Tashkent"));
        LocalDate localDate2 = LocalDate.now(ZoneId.of("Australia/Sydney"));
        System.out.println(localDate1);
        System.out.println(localDate2);

        /*for (String availableZoneId : ZoneId.getAvailableZoneIds()) {
            System.out.println(availableZoneId);
        }*/
        LocalDate minus = localDate1.minusYears(2);
        System.out.println(minus.isLeapYear());
    }
}

package uz.pdp.workingWithTime.timeApi;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonedDateExample {

    public static void main(String[] args) {
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of("Japan"));
        System.out.println(zonedDateTime);
    }
}

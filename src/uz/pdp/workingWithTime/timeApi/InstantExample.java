package uz.pdp.workingWithTime.timeApi;

import java.time.Instant;
import java.time.temporal.ChronoField;

public class InstantExample {
    public static void main(String[] args) {
        Instant now = Instant.now();

        System.out.println(now.getNano());
        System.out.println(now.getEpochSecond());

        System.out.println(now.get(ChronoField.DAY_OF_MONTH));
    }
}

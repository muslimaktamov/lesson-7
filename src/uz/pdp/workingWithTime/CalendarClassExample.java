package uz.pdp.workingWithTime;

import java.util.Calendar;

public class CalendarClassExample {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();

//        calendar.set(Calendar.DATE, 45);
        calendar.roll(Calendar.DATE, 45); //3 + 28

        System.out.println(calendar.getTime());
    }
}

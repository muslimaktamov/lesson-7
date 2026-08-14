package uz.pdp.workingWithTime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimpleDateFormatExample {
    public static void main(String[] args) throws ParseException {
        //format
        //parse

//        format();
//        parse("05/07/1995");
        Date now = new Date();

        ExecutorService executorService = Executors.newFixedThreadPool(20);
        for (int i = 0; i < 40; i++) {
            executorService.execute(()->{
                System.out.println(new Date());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }


    }

    private static void format() {
        Date now = new Date();
        System.out.println(now);
        SimpleDateFormat simpleDateFormat =
                new SimpleDateFormat("dd/MM/yyyy");
        String format = simpleDateFormat.format(now);
        System.out.println(format);
    }

    private static void parse(String format) throws ParseException {
        SimpleDateFormat simpleDateFormat =
                new SimpleDateFormat("dd/MM/yyyy");
        Date date = simpleDateFormat.parse(format);
        System.out.println(date);
    }
}

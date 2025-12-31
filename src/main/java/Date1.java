import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.util.Date;

public class Date1 {
    public static void main(String[] args) {

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE dd-MM-yyyy hh:mm:ss z");
        Date today = new Date();
        System.out.println("simpleDateFormat.format(today) = "+simpleDateFormat.format(today));
        System.out.println("Deprecated simpleDateFormat.format(today) Date = "+today.getDate());
        System.out.println("Deprecated simpleDateFormat.format(today) Day = "+today.getDay());
        System.out.println("Deprecated simpleDateFormat.format(today) Month = "+today.getMonth());
        System.out.println("Deprecated simpleDateFormat.format(today) Year = "+ today.getYear());
        System.out.println();

        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("simpleDateFormat1.format(today) = "+simpleDateFormat1.format(today));

        System.out.println();
        System.out.println("new Date() = "+new Date());

        System.out.println();

        LocalDateTime localDateTime = LocalDateTime.now();

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime);

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.getYear());

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.getMonth());

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.get(ChronoField.YEAR));

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.get(ChronoField.DAY_OF_MONTH));

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.getHour());

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.getMinute());

        System.out.println("localDateTime = LocalDateTime.now() = "+localDateTime.getSecond());

        System.out.println("LocalTime.MIN = "+ LocalTime.MIN);

        System.out.println("LocalTime.MAX = "+ LocalTime.MAX);
    }
}

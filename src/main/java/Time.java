import java.time.ZoneId;
import java.util.Set;

public class Time {
    public static void main(String[] args) {

        System.out.println("ZoneID System Default = "+ ZoneId.systemDefault());
        System.out.println();

        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        availableZoneIds.forEach(System.out::println);
    }
}

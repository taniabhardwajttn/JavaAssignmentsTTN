import java.time.ZonedDateTime;
import java.time.ZoneId;

public class Java8Q10b {

    public static void main(String[] args) {

        System.out.println("India Time: " +
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));

        System.out.println("USA Time: " +
                ZonedDateTime.now(ZoneId.of("America/New_York")));

        System.out.println("UK Time: " +
                ZonedDateTime.now(ZoneId.of("Europe/London")));
    }
}

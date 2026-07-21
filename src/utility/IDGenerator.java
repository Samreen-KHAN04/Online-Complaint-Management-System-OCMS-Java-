package utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class IDGenerator {

    private static final Random random = new Random();

    public static String generateComplaintID() {

        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        int number = random.nextInt(900) + 100;

        return "CMP-" + date + "-" + number;
    }

    public static int generateUserID() {

        return 1000 + random.nextInt(9000);
    }
}
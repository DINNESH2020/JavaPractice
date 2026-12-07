import java.time.*;

public class DateTimeEx {

    public static void main(String[] args) {

        //Clock
        Clock clock = Clock.systemDefaultZone();
        System.out.println("Clock: " + clock);

        //Duration
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 0);
        Duration duration = Duration.between(start, end);
        System.out.println("Duration: " + duration.toHours() + " hours");

        //Instant
        Instant instant = Instant.now();
        System.out.println("Instant: " + instant);

        //LocalDate
        LocalDate date = LocalDate.now();
        System.out.println("LocalDate: " + date);

        //LocalDateTime
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("LocalDateTime: " + dateTime);

        //LocalTime
        LocalTime time = LocalTime.now();
        System.out.println("LocalTime: " + time);

        //MonthDay
        MonthDay monthDay = MonthDay.now();
        System.out.println("MonthDay: " + monthDay);

        //OffsetDateTime
        OffsetDateTime offsetDateTime = OffsetDateTime.now();
        System.out.println("OffsetDateTime: " + offsetDateTime);

        //OffsetTime
        OffsetTime offsetTime = OffsetTime.now();
        System.out.println("OffsetTime: " + offsetTime);

        //Period
        LocalDate joiningDate = LocalDate.of(2022, 6, 15);
        Period period = Period.between(joiningDate, date);

        System.out.println("Period: " + period.getYears() + " years "
                + period.getMonths() + " months "
                + period.getDays() + " days");

        //Year
        Year year = Year.now();
        System.out.println("Year: " + year);
        System.out.println("Leap Year: " + year.isLeap());

        //YearMonth
        YearMonth yearMonth = YearMonth.now();
        System.out.println("YearMonth: " + yearMonth);
        System.out.println("Days in Month: " + yearMonth.lengthOfMonth());

        //ZonedDateTime
        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        System.out.println("ZonedDateTime: " + zonedDateTime);

        //ZoneId
        ZoneId zoneId = ZoneId.of("Asia/Kolkata");
        System.out.println("ZoneId: " + zoneId);
        System.out.println("Indian Time: " + ZonedDateTime.now(zoneId));

        //ZoneOffset
        ZoneOffset zoneOffset = ZoneOffset.of("+05:30");
        System.out.println("ZoneOffset: " + zoneOffset);

        //Month Enum
        Month month = date.getMonth();
        System.out.println("Month: " + month);

        //DayOfWeek Enum
        DayOfWeek day = date.getDayOfWeek();
        System.out.println("DayOfWeek: " + day);
    }
}
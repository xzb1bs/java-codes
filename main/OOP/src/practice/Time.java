package practice;

import java.util.Scanner;

public class Time {
    int hour;
    int minute;
    int second;

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public String toUniversal() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toStandard() {
        String period;
        if (hour >= 12) {
            period = "PM";
        } else {
            period = "AM";
        }

        int standardHour;
        if (hour % 12 == 0) {
            standardHour = 12;
        } else {
            standardHour = hour % 12;
        }
        return String.format("%02d:%02d:%02d %s", standardHour, minute, second, period);
    }

    public void add(Time other) {
        this.second += other.second;
        this.minute += other.minute + this.second / 60;
        this.hour += other.hour + this.minute / 60;
        this.second %= 60;
        this.minute %= 60;
        this.hour %= 24;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("hour-> ");
        int hour = scanner.nextInt();

        System.out.print("minute-> ");
        int minute = scanner.nextInt();

        System.out.print("second-> ");
        int second = scanner.nextInt();

        Time time1 = new Time(hour, minute, second);

        System.out.println(time1.toUniversal());
        System.out.println(time1.toStandard());

        System.out.print("second hour-> ");
        int hour2 = scanner.nextInt();

        System.out.print("second minutes-> ");
        int minute2 = scanner.nextInt();

        System.out.print("2 second-> ");
        int second2 = scanner.nextInt();

        Time time2 = new Time(hour2, minute2, second2);

        time1.add(time2);

        System.out.println(" Universal -> " + time1.toUniversal());
        System.out.println("Standard-> " + time1.toStandard());

        scanner.close();
    }
}


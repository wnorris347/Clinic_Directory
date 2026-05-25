package com.example.cyhealthfrontend.utils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * Class that contains all items and methods needed for
 * general use with all Calendars
 *
 */
public class CalendarUtils {
    /**
     * Date selected by User to manipulate information of.
     */
    public static LocalDate selectedDate;

    /**
     * @author Em Bradley-DeHaan
     *
     * Formats the time into a String to be displayed.
     *
     * @param time Time to format
     * @return Formatted time string
     */
    public static String formattedTime(LocalTime time)  {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
        return time.format(formatter);
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Formats the date into a String to be displayed.
     *
     * @param date Date to format
     * @return Formatted date string
     */
    public static String formattedDate(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        return date.format(formatter);
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Formats the time into a shorter String consisting of only the hour and minutes.
     *
     * @param time Time to format
     * @return Formatted time string
     */
    public static String formattedShortTime(LocalTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return time.format(formatter);
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Formats the date into a String consisting of the month and year.
     *
     * @param date Date to format
     * @return Formatted date string
     */
    public static String monthYearFromDate(LocalDate date)  {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        return date.format(formatter);
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Formats the date into a String consisting of the month and day of the month.
     *
     * @param date Date to format
     * @return Formatted date string
     */
    public static String monthDayFromDate(LocalDate date)   {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d");
        return date.format(formatter);
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Creates an ArrayList of dates within the month of the inputted current date.
     *
     * @param date Current date
     * @return ArrayList containing all days within this month
     */
    public static ArrayList<LocalDate> daysInMonthArray(LocalDate date) {
        ArrayList<LocalDate> daysInMonth = new ArrayList<>();
        YearMonth yearMonth = YearMonth.from(date);

        int totDays = yearMonth.lengthOfMonth();
        LocalDate firstOfMonth = CalendarUtils.selectedDate.withDayOfMonth(1);
        int dayOfWeek = firstOfMonth.getDayOfWeek().getValue() - 2;

        for (int i = 0; i <= 42; ++i)   {
            if (i <= dayOfWeek || i > totDays + dayOfWeek )
                daysInMonth.add(null);
            else
                daysInMonth.add(LocalDate.of(selectedDate.getYear(), selectedDate.getMonth(), i - dayOfWeek));
        }

        return daysInMonth;
    }

    /**
     * @author Em Bradley-DeHaan
     *
     * Creates an ArrayList of dates within the week of the inputted current date.
     *
     * @param selectedDate Inputted date to format
     * @return ArrayList of days within the week
     */
    public static ArrayList<LocalDate> daysInWeekArray(LocalDate selectedDate)  {
        ArrayList<LocalDate> daysInWeek = new ArrayList<>();
        LocalDate current = sundayForDate(selectedDate);
        LocalDate endDate = current.plusWeeks(1);

        while (current.isBefore(endDate))   {
            daysInWeek.add(current);
            current = current.plusDays(1);
        }
        return daysInWeek;
    }

    private static LocalDate sundayForDate(LocalDate current)   {
        LocalDate oneWeekAgo = current.minusWeeks(1);

        while (current.isAfter(oneWeekAgo)) {
            if (current.getDayOfWeek() == DayOfWeek.SUNDAY)
                return current;

            current = current.minusDays(1);
        }
        return null;
    }
}
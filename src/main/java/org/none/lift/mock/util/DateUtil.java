// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.util;


import org.none.lift.mock.constants.Constant;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.ExecutionException;

/**
 * The Class DateUtil.
 *
 */
public final class DateUtil {

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd:MM:yyyy HH:mm:ss:SS");

    private static final String DD_MM_YYYY_DATE_FORMAT = "ddMMyyyy";

    final static SimpleDateFormat timeSDF = new SimpleDateFormat("HH:mm:ss");

    /**
     * Instantiates a new date util.
     */
    private DateUtil() {

    }

    /**
     * The Constant SET_MAX_DATE.
     */
    public static final String SET_MAX_DATE = "19/01/2038 12:00:00";

    /**
     * The Constant SET_MIN_DATE.
     */
    public static final String SET_MIN_DATE = "01/01/1970 12:00:00";

    public static final int TWELVE = 12;

    public static final int ELEVEN = 11;

    /**
     * this method takes input date string in(dd/mm/yyyy format) and return date
     * string in (yyyymmdd'T'HH:mm:ssZ format).
     *
     * @param date input date
     * @return the fdp format date
     * @throws ParseException the parse exception
     */
    public static String getFdpFormatDate(final String date) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN);
        final SimpleDateFormat df = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return df.format(cal.getTime());
    }

    /**
     * this method takes input date string in(yyyymmdd'T'HH:mm:ssZ format) and
     * return date string in (dd/mm/yyyy format).
     *
     * @param date the date
     * @return the gUI format date from fdp format date
     * @throws ParseException the parse exception
     */
    public static String getGUIFormatDateFromFdpFormatDate(String date) throws ParseException {
        if (date.equals("GET_DATA2SHARE_EXPIRY")) {
            return date;
        }
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        final SimpleDateFormat df = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(df.parse(date));
        return sdf.format(cal.getTime());
    }

    /**
     * this method takes input date string in(dd/mm/yyyy HH:ss format) and
     * return date string in (yyyymmdd'T'HH:mm:ssZ format).
     *
     * @param date the date
     * @return the fdp format date with hours and min
     * @throws ParseException the parse exception
     */
    public static String getFdpFormatDateWithHoursAndMin(final String date) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        final SimpleDateFormat df = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return df.format(cal.getTime());
    }

    /**
     * this method takes input date string in(dd/MM/yyyy HH:mm:ss format) and
     * return date string in (yyyyMMdd'T'HH:mm:ssZ format).
     *
     * @param date the date
     * @return the fdp format date with hours minutes and seconds
     * @throws ParseException the parse exception
     */
    public static String getFdpFormatDateWithHoursMinutesANDSeconds(final String date) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        final SimpleDateFormat df = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return df.format(cal.getTime());
    }

    /**
     * this method takes input date string in(yyyymmdd'T'HH:mm:ssZ format) and
     * return date string in (dd/mm/yyyy HH:mm:ss format).
     *
     * @param date the date
     * @return the gUI format date time from fdp date time format
     * @throws ParseException the parse exception
     */
    public static String getGUIFormatDateTimeFromFDPDateTimeFormat(final String date) throws ParseException {
        final SimpleDateFormat df = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        return df.format(getDateTimeFromFDPDateTimeFormat(date).getTime());
    }

    /**
     * this method takes input date string in(yyyymmdd'T'HH:mm:ssZ format) and
     * return calendar in (dd/mm/yyyy HH:mm:ss format).
     *
     * @param date the date
     * @return the date time from fdp date time format
     * @throws ParseException the parse exception
     */
    public static Calendar getDateTimeFromFDPDateTimeFormat(final String date) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return cal;
    }

    /**
     * this method takes input date string in(yyyymmdd format) and return
     * calendar in (dd/mm/yyyy HH:mm:ss format).
     *
     * @param date the date
     * @return the date time from fdp date time format
     * @throws ParseException the parse exception
     */
    public static Calendar getDateFromFDPDatFormat(final String date) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.FDP_DATE_PATTERN);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return cal;
    }

    /**
     * this method return current date string in (dd/mm/yyyy HH:mm:ss format) by
     * adding/subtracting noOfDaysToAddSubtract.
     *
     * @param noOfDaysToAddSubtract the no of days to add subtract
     * @return the date in gui format date
     * @throws ParseException the parse exception
     */
    public static String getDateInGUIFormatDate(final Integer noOfDaysToAddSubtract) throws ParseException {
        final SimpleDateFormat df = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        final Calendar cal = Calendar.getInstance();
        if (noOfDaysToAddSubtract != null) {
            cal.add(Calendar.DAY_OF_MONTH, noOfDaysToAddSubtract);
        }
        return df.format(cal.getTime());
    }

    /**
     * Gets the current date.
     *
     * @param format the format
     * @return the current date
     */
    public static String getCurrentDate(final String format) {
        final Calendar cal = Calendar.getInstance();
        final DateFormat dateFormat = new SimpleDateFormat(format);
        final String currentDate = dateFormat.format(cal.getTime());
        return currentDate;
    }

    /**
     * Gets the prev date.
     *
     * @param format the format
     * @return the prev date
     */
    public static String getPrevDate(final String format) {
        final Calendar cal = Calendar.getInstance();
        final DateFormat dateFormat = new SimpleDateFormat(format);
        cal.add(Calendar.DATE, -1);
        final String prevDate = dateFormat.format(cal.getTime());
        return prevDate;
    }

    /**
     * Gets the next date.
     *
     * @param format the format
     * @return the next date
     */
    public static String getNextDate(final String format) {
        final Calendar cal = Calendar.getInstance();
        final DateFormat dateFormat = new SimpleDateFormat(format);
        cal.add(Calendar.DATE, 1);
        final String prevDate = dateFormat.format(cal.getTime());
        return prevDate;
    }


    /**
     * Gets the next date.
     *
     * @param format the format
     * @return the next date
     * @throws ParseException
     */
    public static String getNextIntervalDate(final String format, final String date, final int interval) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(format);
        final Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        cal.add(Calendar.DATE, interval);
        return sdf.format(cal.getTime());

    }

    /**
     * This method convert string date to calendar date based on pattern.
     *
     * @param dateStr          date string
     * @param parseDatePattern date pattern to be used
     * @return Calendar instance
     * @throws ParseException parse exception if any error while parsing date
     */
    public static Calendar convertStringToCalendarDate(final String dateStr, final String parseDatePattern)
            throws ParseException {

        Calendar cal = null;
        cal = Calendar.getInstance();
        cal.setLenient(false);
        final SimpleDateFormat sdf = new SimpleDateFormat(parseDatePattern);
        cal.setTime(sdf.parse(dateStr));
        return cal;
    }

    /**
     * This method convert calendar date to string.
     *
     * @param cal              calendar object
     * @param parseDatePattern date pattern to parse date
     * @return date as string
     */
    public static String convertCalendarDateToString(final Calendar cal, final String parseDatePattern) {

        String strDate = null;
        if (cal != null) {
            final SimpleDateFormat sdf = new SimpleDateFormat(parseDatePattern);
            strDate = sdf.format(cal.getTime());
        }
        return strDate;
    }

    /**
     * Gets the gUI format date from fdp format date.
     *
     * @param calendar the calendar
     * @return the gUI format date from fdp format date
     * @throws ParseException the parse exception
     */
    public static String getGUIFormatDateFromFdpFormatDate(final Calendar calendar) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        return sdf.format(calendar.getTime());
    }

    /**
     * Compare dates.
     *
     * @param cal1 the cal1
     * @param cal2 the cal2
     * @return the boolean
     */
    public static Boolean compareDates(final Calendar cal1, final Calendar cal2) {
        return (cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH))
                && (cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH))
                && (cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR));
    }

    /**
     * This class is used to parse date time for circle report (Format HH:MM:SS
     * or HH:MM).
     *
     * @param dateToAdd date to be added in input time
     * @param timeValue dateTime
     * @param format    time format
     * @return return null if date can't be parsed else calendar object
     */
    public static Calendar parseReportFileTimeStr(final String dateToAdd, final String timeValue, final String format) {

        Calendar outputDate = null;
        try {
            final Calendar cal = convertStringToCalendarDate(timeValue, format);

            outputDate = convertStringToCalendarDate(dateToAdd, Constant.REPORT_FILE_NAME_DATE_PATTERN);
            outputDate.add(Calendar.HOUR, cal.get(Calendar.HOUR));
            outputDate.add(Calendar.MINUTE, cal.get(Calendar.MINUTE));
            outputDate.add(Calendar.SECOND, cal.get(Calendar.SECOND));
        } catch (final ParseException e) {
            outputDate = null;
        }
        return outputDate;
    }

    /**
     * Gets the date ui string.
     *
     * @param date the date
     * @return the date ui string
     */
    public static String getDateUIString(final Date date) {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN);
        return sdf.format(date);
    }

    /**
     * Gets the date time ui string.
     *
     * @param date the date
     * @return the date time ui string
     */
    public static String getDateTimeUIString(final Date date) {
        final SimpleDateFormat sdf = new SimpleDateFormat(Constant.DATE_PATTERN_WITH_FULL_TIME);
        return sdf.format(date);
    }

    public static String getDateTime() {
        return sdf.format(Calendar.getInstance().getTime());
    }


    public static Calendar getStartDate() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal;
    }

    public static Calendar getEndDate() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal;
    }

    /**
     * Calculates the difference between given date and current date.
     *
     * @param startDate
     */
    public static String calculateDateDifference(Date startDate) {
        int years = 0;
        int months = 0;
        int days = 0;
        StringBuffer totalTimeSpan = new StringBuffer();
        Calendar startDay = Calendar.getInstance();
        startDay.setTimeInMillis(startDate.getTime());
        long currentTime = System.currentTimeMillis();
        Calendar now = Calendar.getInstance();
        now.setTimeInMillis(currentTime);
        years = now.get(Calendar.YEAR) - startDay.get(Calendar.YEAR);
        int currMonth = now.get(Calendar.MONTH) + 1;
        int startMonth = startDay.get(Calendar.MONTH) + 1;
        months = currMonth - startMonth;
        if (months < 0) {
            years--;
            months = TWELVE - startMonth + currMonth;
            if (now.get(Calendar.DATE) < startDay.get(Calendar.DATE))
                months--;
        } else if (months == 0 && now.get(Calendar.DATE) < startDay.get(Calendar.DATE)) {
            years--;
            months = ELEVEN;
        }
        if (now.get(Calendar.DATE) > startDay.get(Calendar.DATE))
            days = now.get(Calendar.DATE) - startDay.get(Calendar.DATE);
        else if (now.get(Calendar.DATE) < startDay.get(Calendar.DATE)) {
            int today = now.get(Calendar.DAY_OF_MONTH);
            now.add(Calendar.MONTH, -1);
            days = now.getActualMaximum(Calendar.DAY_OF_MONTH) - startDay.get(Calendar.DAY_OF_MONTH) + today;
        } else {
            days = 0;
            if (months == TWELVE) {
                years++;
                months = 0;
            }
        }
        totalTimeSpan.append(days + Constant.SPACE + "days" + Constant.SPACE);
        totalTimeSpan.append(months + Constant.SPACE + "months" + Constant.SPACE + "and" + Constant.SPACE);
        totalTimeSpan.append(years + Constant.SPACE + "years");
        return totalTimeSpan.toString();
    }

    /**
     * This method takes input GregorianCalendar date and return string as formatter
     *
     * @param dateToConvert
     * @param formatter     input date
     * @return the fdp format date
     * @throws ParseException the parse exception
     */
    public static String gregorianCalendarToSimpleDateConvertoer(Long dateToConvert, String formatter) {


        SimpleDateFormat fmt = new SimpleDateFormat(formatter);
        String dateFormatted = null;
        try {
            Date date = new Date(dateToConvert);
            dateFormatted = fmt.format(date);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return dateFormatted;
    }


    /**
     * this method takes input date string in(yyyyMMddHHmm format) and return date
     * string in (yyyyMMddHHmm format).
     *
     * @param date input date
     * @return the fdp format date
     * @throws ParseException the parse exception
     */
    public static Calendar getDateTimeFromDateTimeFormatssZ(final Calendar date) throws ParseException {

        Calendar currentDate = Calendar.getInstance();
        SimpleDateFormat fmt = new SimpleDateFormat(Constant.PCR_DATE_PATTERN);
        fmt.setCalendar(date);
        String dateFormatted = fmt.format(date.getTime());
        currentDate.setTime(fmt.parse(dateFormatted));
        return currentDate;
    }

    /**
     * this method takes input date string in(any format) and return date
     * string in (yyyyMMdd'T'HH:mm:ssZ)+(GMT+1)
     *
     * @param srcDate
     * @param parseDatePattern
     * @return time+(GMT+1)
     * @throws ParseException
     */
    public static String getDateTimeFormatGMTPlusOne(final String srcDate, final String parseDatePattern) throws ParseException {
        String strDate = null;
        Calendar cal = null;
        cal = Calendar.getInstance();
        cal.setLenient(false);
        SimpleDateFormat sdf = new SimpleDateFormat(parseDatePattern);
        cal.setTime(sdf.parse(srcDate));
        if (null != cal) {
            sdf = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN);
            //sdf.setTimeZone(TimeZone.getTimeZone("GMT+1"));
            strDate = sdf.format(cal.getTime());
        }
        return strDate;
    }

    /**
     * this method takes input date string in(yyyy-MM-dd HH:mm:ss format) and return calendar.
     *
     * @param date input date
     * @return the fdp format date
     * @throws ParseException the parse exception
     */
    public static Calendar getDateTimeForExpiryDate(final String date) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat(Constant.FDP_DB_SAVE_DATE_PATTERN_II_NO_ZONE);
        Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(date));
        return cal;
    }

    /**
     * This method compare input calendar with current calendar
     *
     * @param sourceCal
     * @return
     */
    public static int compareWithCurrentDate(final Calendar sourceCal) {
        return sourceCal.compareTo(Calendar.getInstance());
    }


    /**
     * Gets the current date.
     *
     * @param format the format
     * @return the current date
     */
    public static String getCurrentDateWithHour(final String format) {
        final Calendar cal = Calendar.getInstance();
        final DateFormat dateFormat = new SimpleDateFormat(format);
        String currentDate = dateFormat.format(cal.getTime());
        final String currenDateHour = currentDate + Constant.UNDERSCORE + cal.get(Calendar.HOUR_OF_DAY);
        return currenDateHour;
    }


    public static String parseExpiryDateRS(String datestr) throws ExecutionException {
        Date date = null;
        SimpleDateFormat dateFormat = null;
        try {
            date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(datestr);
            dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        } catch (ParseException e) {
            throw new ExecutionException("RS date Format is not correct ", e);
        }

        return dateFormat.format(date);
    }


    //numberOfDaysfromCurrentDate
    public static long numberOfDaysfromCurrentDate(Date one, Date two) {
        long difference = (one.getTime() - two.getTime()) / 86400000;
        return Math.abs(difference);
    }


    public static Calendar toCalendar() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        return cal;
    }

    public static void main(String[] args) {
		/*long a = System.currentTimeMillis();
		for (int i = 0;i < 1000;i++) {
			getDateTime();
		}
		long b = System.currentTimeMillis() - a;
		System.out.println(b);*/
		/*String currentDateTime = DateUtil.getCurrentDate("dd-MM-yyyy HH:mm:ss:SS");
		System.out.println(currentDateTime);
		
		System.out.println(getDateTime());
		
		Calendar cal = Calendar.getInstance();
	    cal.setTime(new Date());
	    System.out.println(cal); 
	    
	    Calendar calendar = Calendar.getInstance();
        Date date =  calendar.getTime();
        System.out.println(date);
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, -3);
        Date dateBefore = cal.getTime();
        System.out.println("Dtae before "+dateBefore);
        System.out.println(numberOfDaysfromCurrentDate(dateBefore,date));*/

    }


    // ADDED BY RKAESH SINGH
    public static Time getStartPeakTime() {
        Time timeValue = null;
        String startPeakTime = "20:00:00";
        Calendar cal = Calendar.getInstance();
        cal.setLenient(false);
        try {
            timeSDF.format(cal.getTime());
            cal.setTime(timeSDF.parse(startPeakTime));
            timeValue = new Time(timeSDF.parse(startPeakTime).getTime());
            timeValue = new Time(timeSDF.parse(startPeakTime).getTime());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return timeValue;
    }


    public static Time getEndPeakTime() {
        Time timeValue = null;
        String startPeakTime = "05:00:00";
        Calendar cal = Calendar.getInstance();
        cal.setLenient(false);
        try {
            timeSDF.format(cal.getTime());
            cal.setTime(timeSDF.parse(startPeakTime));
            timeValue = new Time(timeSDF.parse(startPeakTime).getTime());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return timeValue;
    }

    public static Time getInsertTime() {
        Time timeValue = null;
        Date date = new Date();
        timeValue = new Time(date.getTime());
        return timeValue;
    }

    public static Calendar getMMPFormatDate() {
        Calendar dateCalendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat(DD_MM_YYYY_DATE_FORMAT);
        try {
            dateCalendar.setLenient(false);
            dateCalendar.setTime(dateFormat.parse(dateFormat.format(dateCalendar.getTime())));
        } catch (ParseException e1) {
            e1.printStackTrace();
        }
        return dateCalendar;
    }

    /**
     * this method takes input date string in(yyyymmdd'T'HH:mm:ssZ format) and
     * return date string in (dd/mm/yyyy format).
     *
     * @param cal
     * @param parseDatePattern
     * @return the gUI format date from fdp format date
     * @throws ParseException the parse exception
     */
    public static String getFormatExpiryDate(final Calendar cal, final String parseDatePattern) throws ParseException {
        Calendar TempCal = Calendar.getInstance();
        TempCal.setTime(cal.getTime());
        SimpleDateFormat fmt = new SimpleDateFormat(parseDatePattern);
        String dateFormatted = null;
        fmt.setCalendar(TempCal);
        if (cal.getTime().getHours() == 00 || cal.getTime().getHours() == 12) {
            System.out.println("Date 00:00:00 logic is executed in formatCalenderDateBeforeOneDayInTariffOfferId() method.");
            TempCal.add(cal.DATE, -1);
        }
        dateFormatted = fmt.format(TempCal.getTime());
        return dateFormatted;
    }
}

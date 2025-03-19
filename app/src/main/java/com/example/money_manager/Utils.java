package com.example.money_manager;

import java.util.Calendar;

public class Utils {
    public long getStartDayTime(int year,int month,int day){
        month--;
        Calendar calendar = Calendar.getInstance();
        calendar.set(year,month,day,0,0,0);
        return calendar.getTimeInMillis();
    }
    public long getEndDayTime(int year,int month,int day){
        month--;
        Calendar calendar = Calendar.getInstance();
        calendar.set(year,month,day,23,59,59);
        return calendar.getTimeInMillis();
    }
    public long getStartMonthTime(int year,int month){
        month--;
        Calendar calendar = Calendar.getInstance();
        calendar.set(year,month,1,0,0,0);
        return calendar.getTimeInMillis();
    }
    public long getEndMonthTime(int year,int month){
        month--;
        Calendar calendar = Calendar.getInstance();
        calendar.set(year,month,1);
        calendar.set(year,month,calendar.getActualMaximum(Calendar.DAY_OF_MONTH),23,59,59);
        return calendar.getTimeInMillis();
    }
}

package com.company;

import java.time.LocalDate;
import java.time.MonthDay;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;


public class Booking {
    private Long id;
    private Room room;
    private float price;
    private float totalAmount;
    private boolean isPaid;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private BookingStatus status;
    private Client client;
    private static final List<MonthDay> holydays = List.of(
            MonthDay.of(1,1),
            MonthDay.of(1,7),
            MonthDay.of(2,14),
            MonthDay.of(3,8),
            MonthDay.of(5,1),
            MonthDay.of(5,9),
            MonthDay.of(8,27),
            MonthDay.of(8,31) );

    public Booking(Long id, Room room, String checkIn, String checkOut, float totalAmount, Client client) {
        this.id = id;
        this.room = room;
        this.checkIn = LocalDate.parse(checkIn);
        this.checkOut = LocalDate.parse(checkOut);
        calculatePrice();
        this.totalAmount = this.price-totalAmount;
        this.client = client;
        changeStatus();
    }

    private void changeStatus(){
        if (totalAmount==0){
            isPaid = true;
            status = BookingStatus.CONFIRMED;
        }else {
        status=BookingStatus.PENDING;
        }
    }

    public long getBookingDays(LocalDate start, LocalDate end){
        return ChronoUnit.DAYS.between(start, end);
    }

    private void calculatePrice(){
        this.price = room.getPricePerNight()*getBookingDays(checkIn,checkOut);
        if(hasHolidayInInterval()){
            addPriceForHolydays(room.getPricePerNight()*2);
        }
        if (getBookingDays(this.checkIn,this.checkOut)>=10){
            discoundForMoreThanTenDays();
        }
    }
    private static List<LocalDate> generateDaysOfBooking(LocalDate checkIn, LocalDate checkOut){
        List<LocalDate> days = new ArrayList<>();

        while(!checkIn.isAfter(checkOut)){
            days.add(checkIn);
            checkIn = checkIn.plusDays(1);
        }
        return days;
    }
    private boolean hasHolidayInInterval(){
        List<LocalDate> days = generateDaysOfBooking(checkIn, checkOut);
        for (LocalDate day : days) {
            MonthDay d = MonthDay.from(day);
            if(holydays.contains(d)){
                return true;
            }
        }
        return false;
    }

    private void discoundForMoreThanTenDays(){
        //pretNou = pretVechi * (1 - (reducere procente/100))
       this.price = this.price * (1 - ((float) 10 /100));
    }
    private void addPriceForHolydays(float v){
        this.price = v*getBookingDays(this.checkIn, this.checkOut);
    }
    public void cancelBooking() {
        if (getBookingDays(LocalDate.now(),checkIn)<5){
            status = BookingStatus.CANCELLED;
            //no return money
        }else if (getBookingDays(LocalDate.now(),checkIn)>5){
            status = BookingStatus.CANCELLED;
            //return money
            totalAmount = price;
        }else  {
            status = BookingStatus.CANCELLED;
        }

    }
//    GET
    public Long getId() {
        return id;
    }
    public Room getRoom() {
        return room;
    }
    public float getPrice() {
        return price;
    }
    public LocalDate getCheckIn() {
        return checkIn;
    }
    public LocalDate getCheckOut() {
        return checkOut;
    }
    public BookingStatus getStatus() {
        return status;
    }
    public float getTotalAmount() {
        return totalAmount;
    }
    public boolean isPaid() {
        return isPaid;
    }


}

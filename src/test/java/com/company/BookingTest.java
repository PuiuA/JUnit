package com.company;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    private static Room room;
    private static Client client;
    @BeforeAll
    static void setUp() {
//        pricePerNight = 250.0
        room =new Room(2,201,RoomType.SINGLE_ROOM, false,false,false,2);
        client = new Client();
    }

    @Test
    void createBooking(){
        Booking booking = new Booking(1L, room,"2025-12-10","2025-12-13",0, client);
        assertAll("create Booking",
                ()->assertEquals(1L,booking.getId()),
                ()->assertEquals(room,booking.getRoom()),
                ()->assertEquals(750f,booking.getPrice()),
                ()->assertEquals("2025-12-10",booking.getCheckIn().toString()),
                ()->assertEquals("2025-12-13",booking.getCheckOut().toString()),
                ()->assertEquals(BookingStatus.PENDING,booking.getStatus())
                );
    }

    @Test
    void bookingForNineDays(){
        Booking booking = new Booking(1L, room,"2025-12-10","2025-12-20", 0, client);
        assertEquals(10,booking.getBookingDays(booking.getCheckIn(),booking.getCheckOut()));
        assertEquals(2250,booking.getPrice());
    }

    @Test
    void bookingForOneDay(){
        Booking booking = new Booking(1L, room,"2025-12-10","2025-12-11",0, client);
        assertEquals(1,booking.getBookingDays(booking.getCheckIn(),booking.getCheckOut()));
        assertEquals(250,booking.getPrice());
    }

    @Test
    void bookingPriceForNotExpensiveRoom(){
        Booking booking = new Booking(1L, room,"2025-12-10","2025-12-13",0, client);
        assertEquals(250*3,booking.getPrice());
    }

    @Test
    void bookingPriceForExpensiveRoomForMoreThanTenDays(){
        Booking booking = new Booking(1L, room,"2025-12-10","2025-12-20", 0, client);
        assertEquals(2250,booking.getPrice());
    }

    @Test
    void bookingInHolydays(){
        Booking booking = new Booking(1L, room,"2025-02-13","2025-02-15",0, client);
        assertEquals(1000,booking.getPrice());
        assertEquals(250,booking.getRoom().getPricePerNight());
    }

    @Test
    void bookingWithFullAmount(){
        Booking booking = new Booking(1L, room,"2025-02-13","2025-02-15", 300, client);
        assertEquals(700,booking.getTotalAmount());
        assertEquals(1000,booking.getPrice());
        assertEquals(false,booking.isPaid());
    }

    @Test
    void bookingWithPaidAmount(){
        Booking booking = new Booking(1L, room,"2025-02-13","2025-02-15", 1000, client);
        assertEquals(0,booking.getTotalAmount());
        assertTrue(booking.isPaid());
        assertEquals(1000,booking.getPrice());
    }

    @Test
    void requestToCancelBooking(){
        Booking booking = new Booking(1L, room,"2025-02-13","2025-02-15",1000, client);
        booking.cancelBooking();
        assertTrue(booking.isPaid());
        assertEquals(BookingStatus.CANCELLED,booking.getStatus());
    }

    @Test
    void requestToCancelBookingWithoutReturnMoney(){
        Booking booking = new Booking(1L, room,"2025-12-07","2025-12-10",500, client);
        booking.cancelBooking();
        assertFalse(booking.isPaid());
        assertEquals(BookingStatus.CANCELLED,booking.getStatus());
        assertEquals(250,booking.getTotalAmount());
    }
    @Test
    void requestToCancelBookingReturnMoney(){
        Booking booking = new Booking(1L, room,"2025-12-20","2025-12-23",500, client);
        booking.cancelBooking();
        assertEquals(BookingStatus.CANCELLED,booking.getStatus());
        assertEquals(750,booking.getTotalAmount());

    }
}
package com.company;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void createRoom() {
        Room testRoom = new Room(2,201,RoomType.SINGLE_ROOM,
                false,false,false,2);
        assertEquals(RoomType.SINGLE_ROOM, testRoom.getRoomType());
        assertEquals(201,testRoom.getRoomNumber());
        assertEquals(2,testRoom.getFloor());
        assertFalse(testRoom.isHasKitchen());
        assertFalse(testRoom.isHasBalcony());
        assertFalse(testRoom.isHasBeautifulView());
        assertEquals(2, testRoom.getCapacity());
    }

    @Test
    void createRoomWithHighPrice() {
        Room testRoom = new Room(2,202,RoomType.VIP_ROOM,
                true,true,true,4);
        assertEquals(RoomType.VIP_ROOM, testRoom.getRoomType());
        assertEquals(202,testRoom.getRoomNumber());
        assertTrue(testRoom.getPricePerNight()>700);
    }

    @Test
    void createRoomWithLowPrice() {
        Room testRoom = new Room(3,301,RoomType.SINGLE_ROOM,
                true,false,true,1);
        assertEquals(RoomType.SINGLE_ROOM, testRoom.getRoomType());
        assertEquals(301,testRoom.getRoomNumber());
        assertTrue(testRoom.getPricePerNight()<500);
    }

    @Test
    void addReviewRoom() {
        Room testRoom = new Room();

        testRoom.addReview(4);
        assertEquals(4,testRoom.getReview());
    }
    @Test
    void addPositiveReviewsRoom() {
        Room testRoom = new Room();
        testRoom.addReview(4);
        testRoom.addReview(5);
        testRoom.addReview(5);
        assertTrue(testRoom.getReview()>=4);
        assertEquals(3,testRoom.sizeListReview());
    }
    @Test
    void addNegativeReviewsRoom() {
        Room testRoom = new Room();
        testRoom.addReview(1);
        testRoom.addReview(2);
        testRoom.addReview(2);
        testRoom.addReview(3);
        assertTrue(testRoom.getReview()<3f);
        assertEquals(4,testRoom.sizeListReview());
    }
    @Test
    void addInvalidReviewsRoom() {
        Room testRoom = new Room();
        assertThrows(NumberFormatException.class,()->testRoom.addReview(100));
    }

    @Test
    void changePriceForBigReview(){
        Room testRoom = new Room(2,201,RoomType.SINGLE_ROOM,
                false,false,false,2);

        testRoom.addReview(4);
        testRoom.addReview(5);
        testRoom.addReview(5);
        testRoom.addReview(5);
        assertEquals(320f,testRoom.getPricePerNight());
    }

    @Test
    void roomIsNotExpensive(){
        Room testRoom = new Room(2,201,RoomType.SINGLE_ROOM, false,false,false,2);
        assertFalse(testRoom.isExpensive());
    }
    @Test
    void roomIsExpensive(){
        Room testRoom = new Room(2,202,RoomType.VIP_ROOM, true,true,true,4);
        assertTrue(testRoom.isExpensive());
    }
}
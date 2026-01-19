package com.company;

import java.util.ArrayList;

public class Room {
    private Integer floor;
    private Integer roomNumber;
    private RoomType roomType;
    private Boolean hasKitchen;
    private Boolean hasBalcony;
    private Boolean hasBeautifulView;
    private Float pricePerNight;
    private Float review;
    private final ArrayList<Integer> reviews = new ArrayList<>();
    private Integer capacity;

    public  Room(Integer floor, Integer roomNumber, RoomType roomType, Boolean hasKitchen, Boolean hasBalcony, Boolean hasBeautifulView, Integer capacity) {
        this.floor = floor;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.hasKitchen = hasKitchen;
        this.hasBalcony = hasBalcony;
        this.hasBeautifulView = hasBeautifulView;
        this.capacity = capacity;
        this.pricePerNight = roomType.getPrice();
        calculatePrice();
    }
    public Room(){}

    private void calculatePrice() {
        this.pricePerNight += addPrice() + addPriceForCapacity();

    }
    private float addPrice() {
        if (!hasKitchen && !hasBeautifulView && !hasBalcony) {
            return 30f;
        }
        if(hasKitchen && hasBeautifulView && hasBalcony) {
            return pricePerNight*1.5f;
        }else if(hasKitchen && hasBeautifulView) {
            return pricePerNight*1.2f;
        }else if(hasBeautifulView && hasBalcony) {
            return pricePerNight * 1.4f;
        }else {
            return pricePerNight*0.5f;
        }
    }
    private float addPriceForCapacity() {
        return capacity*10f;
    }
    public void addReview(Integer review) {
        if (review>5 || review<1) {
            throw new NumberFormatException("Invalid input");
        }
        reviews.add(review);
        if (reviews.size()>3) {recalculatePrice();}
        this.review = reviewAvg();
    }
    private Float reviewAvg() {
        int sum = 0;
        for (Integer review : reviews) {
            sum += review;
        }
        return (float) (sum/reviews.size());
    }
    public Integer sizeListReview(){
        return reviews.size();
    }
    private void recalculatePrice(){
        if (reviewAvg()>3) {
            this.pricePerNight += 70;
        }
    }
    public boolean isExpensive(){
        return (pricePerNight>700)?true:false;
    }

    //GET
    public Integer getFloor() {
        return floor;
    }
    public Integer getRoomNumber() {
        return roomNumber;
    }
    public RoomType getRoomType() {
        return roomType;
    }
    public Boolean isHasKitchen() {
        return hasKitchen;
    }
    public Boolean isHasBalcony() {
        return hasBalcony;
    }
    public Boolean isHasBeautifulView() {
        return hasBeautifulView;
    }
    public Float getPricePerNight() {
        return pricePerNight;
    }
    public Float getReview() {
        return review;
    }
    public Integer getCapacity() {
        return capacity;
    }


}

package com.example.projet;

public class PlaceOccupancy {
    private String placeName;
    private int numberOfPeople;
    private int capacity;

    public PlaceOccupancy() {
        // Required empty constructor for Firebase
    }

    public PlaceOccupancy(String placeName, int numberOfPeople, int capacity) {
        this.placeName = placeName;
        this.numberOfPeople = numberOfPeople;
        this.capacity = capacity;
    }

    public String getPlaceName() {
        return placeName;
    }

    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
} 
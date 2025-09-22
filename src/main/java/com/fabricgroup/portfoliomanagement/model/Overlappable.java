package com.fabricgroup.portfoliomanagement.model;

public interface Overlappable {

    String name();

    boolean isOverlapping(Overlappable overlappable);
}

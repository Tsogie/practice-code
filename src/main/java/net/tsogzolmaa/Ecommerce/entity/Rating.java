package net.tsogzolmaa.Ecommerce.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class Rating {
    private double stars;
    private int count;

    // Constructors, getters, and setters
    public Rating() {}

    public Rating(double stars, int count) {
        this.stars = stars;
        this.count = count;
    }

    public double getStars() {
        return stars;
    }

    public void setStars(double stars) {
        this.stars = stars;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

package com.example.listycitylab6;

import androidx.annotation.NonNull;
import java.util.Objects;

/**
 * Represents a city with a name and a province.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * Constructor for City.
     * @param city name of the city
     * @param province name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns city name.
     */
    public String getCityName() {
        return city;
    }

    /**
     * Returns province name.
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Used to sort cities alphabetically.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Defines equality between City objects.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

    @NonNull
    @Override
    public String toString() {
        return city + ", " + province;
    }
}
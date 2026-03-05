package com.example.listycitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores and manages a list of cities.
 */
public class CityList {

    private ArrayList<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list.
     * @param city city to add
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns the sorted list of cities.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if a city exists in the list.
     * @param city city to check
     * @return true if city exists
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list.
     * @param city city to delete
     * @throws IllegalArgumentException if city does not exist
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Counts number of cities in the list.
     */
    public int countCities() {
        return cities.size();
    }
}
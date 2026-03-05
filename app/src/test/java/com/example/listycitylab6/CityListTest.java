package com.example.listycitylab6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    private CityList mockCityList() {
        CityList list = new CityList();
        list.add(mockCity());
        return list;
    }

    @Test
    void testHasCity() {
        CityList list = mockCityList();

        assertTrue(list.hasCity(new City("Edmonton", "Alberta")));
        assertFalse(list.hasCity(new City("Regina", "Saskatchewan")));
    }

    @Test
    void testDeleteRemovesCity() {
        CityList list = mockCityList();

        list.delete(new City("Edmonton", "Alberta"));

        assertEquals(0, list.countCities());
    }

    @Test
    void testDeleteThrowsException() {
        CityList list = mockCityList();

        assertThrows(IllegalArgumentException.class, () -> {
            list.delete(new City("Karachi", "Sindh"));
        });
    }

    @Test
    void testCountCities() {
        CityList list = new CityList();

        list.add(new City("Edmonton", "Alberta"));
        list.add(new City("Regina", "Saskatchewan"));

        assertEquals(2, list.countCities());
    }
}
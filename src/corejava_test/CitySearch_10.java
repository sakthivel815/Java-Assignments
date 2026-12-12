package corejava_test;

import java.util.ArrayList;

public class CitySearch_10 {
    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();

        cities.add("Chennai");
        cities.add("Madurai");
        cities.add("Coimbatore");
        cities.add("Trichy");
        cities.add("Salem");

        String searchCity = "Chennai";

        if (cities.contains(searchCity)) {
            System.out.println(searchCity + " is present");

        } else {
            System.out.println(searchCity + " is not present");
        }
    }
}


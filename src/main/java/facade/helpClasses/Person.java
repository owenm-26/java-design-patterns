package facade.helpClasses;

import jdk.nashorn.internal.runtime.regexp.joni.exception.ValueException;

import java.util.HashMap;

public class Person {
    private String name;
    private String location;
    float[] coordinates;

    final static HashMap<String, float[]> LOCATION_TO_COORDINATES = new HashMap<>();

    static {
        LOCATION_TO_COORDINATES.put("CHICAGO", new float[]{41.8832f, -87.6324f});
        LOCATION_TO_COORDINATES.put("NEW YORK", new float[]{40.7128f, -74.0060f});
        LOCATION_TO_COORDINATES.put("SAN FRANCISCO", new float[]{37.7749f, -122.4194f});
    }
    public Person(String name, String location){
        this.name = name;
        String standardizedLocation = location.toUpperCase();
        validateLocation(standardizedLocation);
        this.location = standardizedLocation;
        this.coordinates = LOCATION_TO_COORDINATES.get(standardizedLocation);
    }
    private static void validateLocation(String location){
        if(!LOCATION_TO_COORDINATES.containsKey(location)){
            throw new ValueException(String.format("%s not in Locations Map", location));
        }
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public static double getEuclideanDistance(Person p1, Person p2){
        /*
        Returns the net distance between two people
         */
        double deltaX = p2.coordinates[0] - p1.coordinates[0];
        double deltaY = p2.coordinates[1] - p1.coordinates[1];
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}

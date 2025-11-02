package facade.services;

import facade.helpClasses.DistanceEstimate;
import facade.helpClasses.Person;

public class PigeonMailService implements DistanceEstimate {

    private final Subsystems.WeatherService weatherService = new Subsystems.WeatherService();
    private final Subsystems.PigeonTrainingCenter trainingCenter = new Subsystems.PigeonTrainingCenter();

    @Override
    public int getDaysNeededEstimate(double distance) {
        return (int) Math.ceil(distance * 1.0);
    }

    public boolean prepareForFlight() {
        System.out.println("🐦 Training pigeon...");
        trainingCenter.assignPigeon();
        boolean goodWeather = weatherService.checkForecast();
        System.out.println("Weather is good: " + goodWeather);
        return goodWeather;
    }

    public void sendMessage(String message, Person sender, Person receiver) {
        System.out.printf("Pigeon flies from %s to %s carrying: \"%s\"%n",
                sender.getName(), receiver.getName(), message);
    }
}

package facade.services;

import facade.helpClasses.Person;

public class Subsystems {
    public static class WeatherService {
        public boolean checkForecast() {
            System.out.println("🌤 Checking weather forecast...");
            return Math.random() > 0.2; // 80% chance of good weather
        }
    }

    public static class PigeonTrainingCenter {
        public void assignPigeon() {
            System.out.println("🕊 Assigning a trained pigeon...");
        }
    }

    public static class BillingSystem {
        public void chargeAccount(Person person) {
            System.out.println("💳 Billing account for: " + person.getName());
        }
    }

    public static class TrackingService {
        public void createShipment(Person sender, Person receiver) {
            System.out.printf("📍 Tracking shipment from %s to %s%n", sender.getName(), receiver.getName());
        }
    }

}

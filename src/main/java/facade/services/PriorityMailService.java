package facade.services;

import facade.helpClasses.DistanceEstimate;
import facade.helpClasses.Person;

public class PriorityMailService implements DistanceEstimate {

    private final Subsystems.TrackingService trackingService = new Subsystems.TrackingService();
    private final Subsystems.BillingSystem billingSystem = new Subsystems.BillingSystem();

    @Override
    public int getDaysNeededEstimate(double distance) {
        return (int) Math.ceil(distance * 0.1);
    }

    public void authenticate() {
        System.out.println("🔐 Authenticating with Postal API...");
    }

    public void sendPackage(String message, Person sender, Person receiver) {
        trackingService.createShipment(sender, receiver);
        billingSystem.chargeAccount(sender);
        System.out.printf("📦 Priority mail sent from %s to %s with message: \"%s\"%n",
                sender.getName(), receiver.getName(), message);
    }
}

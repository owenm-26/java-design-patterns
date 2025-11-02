import java.time.LocalDate;
import java.util.HashMap;
import java.util.PriorityQueue;

public class MessageSendingFacade {
    public static HashMap<Service, DistanceEstimate> services = new HashMap<>();

    static{
        services.put(Service.PIGEON, new PigeonMailService());
        services.put(Service.PRIORITY_MAIL, new PriorityMailService());
    }
    public void sendMessage(String message, LocalDate deadline, Person sender, Person receiver){
        LocalDate today = LocalDate.now();

        // make sure the deadline hasn't passed
        if (deadline.isBefore(today)){
            throw new IllegalArgumentException("Deadline has already past");
        }

        // Decide what method to send the message, based on deadline
        double euclideanDistance = getEuclideanDistance(sender, receiver);
        PriorityQueue<Pair> daysEstimateHeap = getAllSendMethodEstimates(euclideanDistance);
        Service deliveryMethod = null;
        LocalDate deliveryDate = null;

        while (!daysEstimateHeap.isEmpty()){
            Pair item = daysEstimateHeap.remove();
            LocalDate estimatedDelivery = today.plusDays(item.daysEstimate);

            if (estimatedDelivery.isAfter(deadline)) break;

            deliveryDate = estimatedDelivery;
            deliveryMethod = item.serviceName;

        }

        System.out.println("\n📨 Preparing to send message...");
        if (deliveryMethod.equals(Service.PIGEON)) {
            PigeonMailService pigeon = (PigeonMailService) services.get(Service.PIGEON);
            if (pigeon.prepareForFlight()) {
                pigeon.sendMessage(message, sender, receiver);
            } else {
                System.out.println("🚫 Weather not suitable for pigeons. Switching to Priority Mail...");
                deliveryMethod = Service.PRIORITY_MAIL;
                ((PriorityMailService) services.get(Service.PRIORITY_MAIL)).sendPackage(message, sender, receiver);
            }
        } else {
            PriorityMailService priority = ((PriorityMailService) services.get(Service.PRIORITY_MAIL));
            priority.authenticate();
            priority.sendPackage(message, sender, receiver);
        }
        System.out.printf("✉️✅Sent %s's message to %s via %s. Delivery Date: %s%n",
                sender.getName(), receiver.getName(), deliveryMethod, deliveryDate);

    }
    private static double getEuclideanDistance(Person p1, Person p2){
        /*
        Returns the net distance between two people
         */
        double deltaX = p2.coordinates[0] - p1.coordinates[0];
        double deltaY = p2.coordinates[1] - p1.coordinates[1];
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    private PriorityQueue<Pair> getAllSendMethodEstimates(double distance){
        PriorityQueue<Pair> heap = new PriorityQueue<>();

        for (Service service: services.keySet()){
            int estimate = services.get(service).getDaysNeededEstimate(distance);
            heap.add(new Pair(estimate, service));
        }

        return heap;
    }
}

package facade.helpClasses;

public class Pair implements Comparable<Pair> {
    public final int daysEstimate;
    public final Service serviceName;

    public Pair(int daysEstimate, Service serviceName) {
        this.daysEstimate = daysEstimate;
        this.serviceName = serviceName;
    }

    @Override
    public int compareTo(Pair other) {
        return Integer.compare(this.daysEstimate, other.daysEstimate);
    }
}

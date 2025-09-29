public class Patieeeeeeent implements Comparable<Patieeeeeeent> {
    private String name;
    private int priority;
    private String condition;
    private String arrivalTime;

    public Patieeeeeeent(String name, int priority, String condition, String arrivalTime) {
        this.name = name;
        this.priority = priority;
        this.condition = condition;
        this.arrivalTime = arrivalTime;
    }
    public int kuhaUgPriority() {
        return priority;
    }
    public String kuhaUgArrivalTime() {
        return arrivalTime;
    }
    public String KuhaUgName() {
        return name;
    }
    public String kuhaUgCondition() {
        return condition;
    }
    @Override
    public int compareTo(Patieeeeeeent other) {
        if (this.kuhaUgPriority() != other.kuhaUgPriority()) {
         return Integer.compare(this.kuhaUgPriority(), other.kuhaUgPriority());
        }
     return this.kuhaUgArrivalTime().compareTo(other.kuhaUgArrivalTime());
    }

    @Override
    public String toString() {
        return "[P" + kuhaUgPriority() + "] " + KuhaUgName() + " - "
                + kuhaUgCondition() + " (" + kuhaUgArrivalTime() + ")";
    }
}

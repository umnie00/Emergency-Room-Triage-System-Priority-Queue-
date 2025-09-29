
public class Patieeeeeeent {
	class Patient implements Comparable<Patient> {
	    private String name;
	    private int priority;
	    private String condition;
	    private String arrivalTime;
	 
	    public Patient(String name, int priority, String condition, String arrivalTime) {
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
	    public int compareTo(Patient other) {
	        // Compare by priority first
	        if (this.priority != other.priority) {
	            return Integer.compare(this.priority, other.priority);
	        }
	        // Then compare by arrival time (earlier comes first)
	        return this.arrivalTime.compareTo(other.arrivalTime);
	    }
	 
	    @Override
	    public String toString() {
	        return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";
	    }
}}

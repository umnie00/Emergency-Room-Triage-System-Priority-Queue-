import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class ERQUEUEEEEEE {
private PriorityQueue<Patieeeeeeent> queue;
public ERQUEUEEEEEE() {
	queue = new PriorityQueue<>();
}
public void arrive(String name, int priority, String condition, String time) {
	Patieeeeeeent patient = new Patieeeeeeent(name, priority, condition, time);
	queue.add(patient);
}
public void treatNext() {
	if (queue.isEmpty()) {
		System.out.println(">>> No patients to treat.");
	} else {
		Patieeeeeeent next = queue.poll();
		System.out.println("\n>>> Treating patient now...");
		System.out.println("Treated: " + next.toString());
	}
}
public void displayQueue() {
	System.out.println("\n=== UPDATED QUEUE ===");
	System.out.println("Patients Waiting: " + queue.size());

	List<Patieeeeeeent> patients = new ArrayList<>(queue);
	Collections.sort(patients);

	int i = 1;
	for (Patieeeeeeent p : patients) {
		System.out.println(i + ". [P" + p.kuhaUgPriority() + "] "
							   + p.KuhaUgName() + " - "
							   + p.kuhaUgCondition() + " ("
							   + p.kuhaUgArrivalTime() + ")");
		i++;
	}
    }
}

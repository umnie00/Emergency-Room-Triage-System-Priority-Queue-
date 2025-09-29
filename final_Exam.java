import java.util.*;
 



public class final_Exam {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ERQueue er = new ERQueue();
	 
	        boolean running = true;
	        while (running) {
	        		choose();
	            int choice = sc.nextInt();
	            sc.nextLine(); // consume newline
	 
	            switch (choice) {
	                case 1:
	                    System.out.print("Enter patient name: ");
	                    String name = sc.nextLine();
	 
	                    System.out.print("Enter priority (1=Critical, 2=Serious, 3=Stable, 4=Minor): ");
	                    int priority = sc.nextInt();
	                    sc.nextLine();
	 
	                    System.out.print("Enter condition: ");
	                    String condition = sc.nextLine();
	 
	                    System.out.print("Enter arrival time (HH:mm): ");
	                    String time = sc.nextLine();
	 
	                    er.arrive(name, priority, condition, time);
	                    break;
	 
	                case 2:
	                    er.displayQueue();
	                    break;
	 
	                case 3:
	                    er.treatNext();
	                    break;
	 
	                case 4:
	                    running = false;
	                    System.out.println("Exiting ER system...");
	                    break;
	 
	                default:
	                    System.out.println("Invalid choice, try again.");
	            }
	        }
	        sc.close();
	    }
	 
	 
	 
	public static void choose() {
		 System.out.println("\n--- ER TRIAGE MENU ---");
		 System.out.println("1. Add Patient"
		 		+ "2. Display Queue\n"
		 		+ "3. Treat Next Patient\n"
		 		+ "4. 3. Treat Next Patient\n"
		 		+ "4. Exit\n"
		 		+ "Enter choice: ");
	 }
}
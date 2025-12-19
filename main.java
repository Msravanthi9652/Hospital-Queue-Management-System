import java.util.*;
class Patient implements Comparable<Patient>{
    String name;
    int age;
    String problem;
    int priority;
    Patient(String name,int age,String problem,int priority){
    this.name=name;
    this.age=age;
    this.problem=problem;
    this.priority=priority;
    }
    public int compareTo(Patient p){
        return Integer.compare(this.priority,p.priority);
    }
}
public class Main{
    public static void main(String[] args){
        PriorityQueue<Patient> hosqueue=new PriorityQueue<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the Hospit Queue System");
        System.out.println("Enter patient details.Type 'exit 'to stop");
        while(true){
            System.out.print("Enter patient name:  ");
        String name=sc.nextLine();
        if(name.equalsIgnoreCase("exit")){
            break;
        }
        System.out.print("Enter patient age:  ");
        int age=sc.nextInt();
        System.out.print("Enter patient problem:  ");
        String problem=sc.nextLine();
        sc.nextLine();
        System.out.println("Priority: (1- Emeregency,2-Appointment,3-general):");
        System.out.print("Enter patient priority:  ");
        int priority=sc.nextInt();
        sc.nextLine();
        hosqueue.add(new Patient(name,age,problem,priority));
        System.out.println("Patient added to the queue.");
        }
        System.out.println("Patients are being treated in a order:");
        while(!hosqueue.isEmpty()){
            Patient cur=hosqueue.poll();
            System.out.println("Treating: "+cur.name+" || age: "+cur.age+" || problem: "+cur.problem+" || priority: "+cur.priority);
        }
        sc.close();
    }
}

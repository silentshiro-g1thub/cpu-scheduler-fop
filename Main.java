import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        List<Process> processes = new ArrayList<>();

        System.out.print("How many processes will you create?: ");
        int numProcesses = sc.nextInt();

        for (int i = 0; i < numProcesses; i++) {
            String id = "P" + (i + 1);

            int burst;
            do {
                System.out.print("Enter burst time for " + id + ": ");
                burst = sc.nextInt();
                if (burst <= 0) {
                    System.out.println("Burst time must be at least 1.");
                }
            } while (burst <= 0);

            System.out.print("Enter arrival time for " + id + ": ");
            int arrival = sc.nextInt();

            processes.add(new Process(id, arrival, burst));
            System.out.println();
        }

        System.out.println("=CORE ALGORITHM=");
        System.out.println("1.) FCFS");
        System.out.println("2.) SJF");
        System.out.println("3.) SRTF");
        System.out.println("4.) ROUNDROBIN");
        System.out.println("Please choose your desired algorithm.");

        int choice = sc.nextInt();
        SchedulingAlgorithm algo;

        switch(choice){
            case 1:
                algo = new FCFS();
                break;
            case 2:
                algo = new SJF();
                break;
            case 3:
                algo = new SRTF();
                break;
            case 4:
                int quantum;
                do {
                    System.out.print("Enter time quantum: ");
                    quantum = sc.nextInt();
                    if (quantum <= 0) {
                        System.out.println("Time quantum must be at least 1.");
                    }
                } while (quantum <= 0);
                algo = new ROUNDROBIN(quantum);
                break;
            default:
                System.out.println("No inputs or invalid inputs");
                sc.close();
                return;
        }

        algo.run(processes);
        sc.close();
    }
}
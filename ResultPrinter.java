import java.util.ArrayList;
import java.util.List;

public class ResultPrinter {

    public static void print(List<Process> processes) {
        double totalWait = 0;
        double totalTurnaround = 0;


        List<Process> sorted = new ArrayList<>(processes);
        sorted.sort((a, b) -> Integer.compare(
                Integer.parseInt(a.id.substring(1)),
                Integer.parseInt(b.id.substring(1))));

        String format = "%-6s%-10s%-8s%-8s%-12s%-10s%n";
        System.out.println();
        System.out.printf(format, "ID", "Arrival", "Burst", "Exit", "Turnaround", "Waiting");

        for (Process p : sorted) {
            p.turnaroundTime = p.completionTime - p.arrivalTime;
            p.waitingTime = p.turnaroundTime - p.burstTime;
            totalWait += p.waitingTime;
            totalTurnaround += p.turnaroundTime;

            System.out.printf(format, p.id, p.arrivalTime, p.burstTime,
                    p.completionTime, p.turnaroundTime, p.waitingTime);
        }

        System.out.printf("%nAverage Waiting Time: %.2f%n", totalWait / processes.size());
        System.out.printf("Average Turnaround Time: %.2f%n", totalTurnaround / processes.size());
    }
}
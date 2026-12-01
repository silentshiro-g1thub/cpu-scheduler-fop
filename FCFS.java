import javax.xml.transform.Result;
import java.util.List;

public class FCFS implements SchedulingAlgorithm {

    @Override
    public void run(List<Process> processes) {
        processes.sort((a, b) -> Integer.compare(a.arrivalTime, b.arrivalTime));

        int time = 0;
        System.out.println("\n--- GANTT CHART (FCFS) ---");

        for (Process p : processes) {
            if (time < p.arrivalTime) {
                System.out.println("[" + time + " -> IDLE -> " + p.arrivalTime + "]");
                time = p.arrivalTime;
            }
            System.out.print("[" + time + " -> " + p.id + " -> ");
            time += p.burstTime;
            System.out.println(time + "]");

            p.completionTime = time;
        }

        ResultPrinter.print(processes);
    }
}

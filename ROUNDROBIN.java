import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ROUNDROBIN implements SchedulingAlgorithm {
    private final int quantum;

    public ROUNDROBIN(int quantum) {
        this.quantum = quantum;
    }

    @Override
    public void run(List<Process> processes) {
        processes.sort((a, b) -> Integer.compare(a.arrivalTime, b.arrivalTime));

        Queue<Process> readyQueue = new LinkedList<>();
        int n = processes.size();
        int nextArrival = 0;
        int done = 0;
        int time = 0;

        System.out.println("\n--- GANTT CHART (Round Robin, q = " + quantum + ") ---");

        while (done < n) {
            while (nextArrival < n && processes.get(nextArrival).arrivalTime <= time) {
                readyQueue.add(processes.get(nextArrival++));
            }

            if (readyQueue.isEmpty()) {
                int next = processes.get(nextArrival).arrivalTime;
                System.out.println("[" + time + " -> IDLE -> " + next + "]");
                time = next;
                continue;
            }

            Process current = readyQueue.poll();
            int runTime = Math.min(quantum, current.remainingTime);

            System.out.print("[" + time + " -> " + current.id + " -> ");
            time += runTime;
            current.remainingTime -= runTime;
            System.out.println(time + "]");

            while (nextArrival < n && processes.get(nextArrival).arrivalTime <= time) {
                readyQueue.add(processes.get(nextArrival++));
            }

            if (current.remainingTime > 0) {
                readyQueue.add(current);
            } else {
                current.completionTime = time;
                done++;
            }
        }

        ResultPrinter.print(processes);
    }
}

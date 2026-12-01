import java.util.List;

public class SJF implements SchedulingAlgorithm {

    @Override
    public void run(List<Process> processes) {
        int n = processes.size();
        boolean finished[] = new boolean[n];
        int done = 0;
        int time = 0;

        System.out.println("\n--- GANTT CHART (SJF) ---");

        while (done < n) {
            int best = -1;
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (!finished[i] && p.arrivalTime <= time) {
                    if (best == -1 || p.burstTime < processes.get(best).burstTime){
                        best = i;
                    }
                }
            }

            if (best == -1) {
                time++;
                continue;
            }

            Process p = processes.get(best);
            System.out.print("[" + time + " -> " + p.id + " -> ");
            time += p.burstTime;
            System.out.println(time + "]");

            p.completionTime = time;
            finished[best] = true;
            done++;
        }

        ResultPrinter.print(processes);
    }
}

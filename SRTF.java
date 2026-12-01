import java.util.List;

public class SRTF implements SchedulingAlgorithm {

    @Override
    public void run(List<Process> processes) {
        int n = processes.size();
        int done = 0;
        int time = 0;

        String lastId = "";

        int segmentStart = 0;

        System.out.println("\n--- GANTT CHART (SRTF) ---");

        while (done < n) {

            Process current = null;
            for (Process p : processes) {
                if (p.arrivalTime <= time && p.remainingTime > 0) {
                    if (current == null || p.remainingTime < current.remainingTime) {
                        current = p;
                    }
                }
            }

            String runningId = (current == null) ? "IDLE" : current.id;

            if (!runningId.equals(lastId)) {
                if (!lastId.isEmpty()){
                    System.out.println("[" + segmentStart + " -> " + lastId + "]" + time + "]");
                }
                lastId = runningId;
                segmentStart = time;
            }

            if (current != null) {
                current.remainingTime--;
                if (current.remainingTime == 0) {
                    current.completionTime = time + 1;
                    done++;
                }
            }
            time++;
        }
        System.out.println("[" + segmentStart + " -> " + lastId + "]" + time + "]");
        ResultPrinter.print(processes);
    }
}

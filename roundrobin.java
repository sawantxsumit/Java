import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

 class Process {
    int id;
    int arrivalTime;
    int burstTime;
    int remainingTime;
    int completionTime;

    public Process(int id, int arrivalTime, int burstTime) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.completionTime = 0;
    }
}

public class roundrobin{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of processes:");
        int n = sc.nextInt();

        System.out.println("Enter the time quantum:");
        int timeQuantum = sc.nextInt();

        Process[] processes = new Process[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter arrival time and burst time for process " + (i + 1) + ":");
            int arrivalTime = sc.nextInt();
            int burstTime = sc.nextInt();
            processes[i] = new Process(i + 1, arrivalTime, burstTime);
        }

        // Sort processes by arrival time
        java.util.Arrays.sort(processes, (p1, p2) -> Integer.compare(p1.arrivalTime, p2.arrivalTime));

        Queue<Process> queue = new LinkedList<>();
        int currentTime = 0;
        int completedProcesses = 0;

        while (completedProcesses < n) {
            // Add processes that have arrived to the queue
            for (Process p : processes) {
                if (p.arrivalTime <= currentTime && p.remainingTime > 0 && !queue.contains(p)) {
                    queue.add(p);
                }
            }

            if (queue.isEmpty()) {
                currentTime++;
                continue;
            }

            Process currentProcess = queue.poll();
            int executionTime = Math.min(timeQuantum, currentProcess.remainingTime);

            currentTime += executionTime;
            currentProcess.remainingTime -= executionTime;

            if (currentProcess.remainingTime == 0) {
                currentProcess.completionTime = currentTime;
                completedProcesses++;
            } else {
                queue.add(currentProcess);
            }
        }

        // Calculate turnaround time and waiting time
        System.out.println("\nProcess\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (Process p : processes) {
            int turnaroundTime = p.completionTime - p.arrivalTime;
            int waitingTime = turnaroundTime - p.burstTime;
            System.out.printf("P%d\t%d\t%d\t%d\t\t%d\t\t%d\n", p.id, p.arrivalTime, p.burstTime, p.completionTime, turnaroundTime, waitingTime);
        }

        sc.close();
    }
}

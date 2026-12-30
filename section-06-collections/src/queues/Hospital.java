package queues;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Hospital {
    record Patient(String name, int level) {}

    public static void main(String[] args) {
        PriorityQueue<Patient> patients = new PriorityQueue<>(
                Comparator.comparingInt(Patient::level)
        );

        patients.offer(new Patient("Adam", 3));
        patients.offer(new Patient("Grace", 1));
        patients.offer(new Patient("Nina", 2));

        while (!patients.isEmpty()) {
            Patient patient = patients.poll();
            System.out.println(patient.name()
                    + ": level " + patient.level());
        }
    }
}

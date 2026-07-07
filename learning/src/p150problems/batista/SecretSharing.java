package p150problems.batista;

import java.util.*;

public class SecretSharing {
    List<Integer> findAllPeople(int numPersons, int[][] meetings, int known) {
        Arrays.sort(meetings, (x, y) -> Integer.compare(x[2], y[2]));


        Set<Integer> currentSecretHolders = new HashSet<>();
        currentSecretHolders.add(0);
        currentSecretHolders.add(known);

        int i = 0;
        while (i < meetings.length) {
            int time = meetings[i][2];

            //simulate time as graph
            Map<Integer, List<Integer>> graph = new HashMap<>();

            while (i < meetings.length && meetings[i][2] == time) {
                int[] meeting = meetings[i];
                int personX = meeting[0];
                int personY = meeting[1];
                graph.computeIfAbsent(personX, k -> new ArrayList<>()).add(personY);
                graph.computeIfAbsent(personY, k -> new ArrayList<>()).add(personX);
                i++;
            }

            Set<Integer> allPersons = graph.keySet();
            Queue<Integer> q = new LinkedList<>();
            for (int person : allPersons) {
                if (currentSecretHolders.contains(person)) {
                    q.offer(person);
                }
            }
            Set<Integer> visited = new HashSet<>(q);

            while (!q.isEmpty()) {
                int person = q.poll();

                for (int nextPerson : graph.get(person)) {
                    if (!visited.contains(nextPerson)) {
                        q.offer(nextPerson);
                        visited.add(nextPerson);
                        currentSecretHolders.add(nextPerson);
                    }
                }
            }

        }


        return new ArrayList<>(currentSecretHolders);
    }
}

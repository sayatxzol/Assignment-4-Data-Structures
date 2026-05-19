import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {

    private Map<Vertex<V>, Double> distances;

    public DijkstraSearch() {

        distances = new HashMap<>();
    }

    @Override
    public void search(Vertex<V> start) {

        PriorityQueue<Vertex<V>> queue =
                new PriorityQueue<>(
                        (v1, v2) ->
                                Double.compare(
                                        distances.get(v1),
                                        distances.get(v2)
                                )
                );

        distances.put(start, 0.0);

        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            if (visited.contains(current)) {
                continue;
            }

            visited.add(current);

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();

                double weight = entry.getValue();

                double currentDistance = distances.get(current);

                double newDistance = currentDistance + weight;

                if (!distances.containsKey(neighbor)
                        || newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);

                    queue.add(neighbor);
                }
            }
        }

        printResult();
    }

    private void printResult() {

        for (Map.Entry<Vertex<V>, Double> entry :
                distances.entrySet()) {

            System.out.println(
                    entry.getKey() + " -> " + entry.getValue()
            );
        }
    }
}
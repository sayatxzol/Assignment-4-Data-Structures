import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    @Override
    public void search(Vertex<V> start) {

        Queue<Vertex<V>> queue = new LinkedList<>();

        queue.add(start);

        visited.add(start);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            System.out.println(current);

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }
    }
}
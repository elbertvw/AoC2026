package nl.elbertvw.aoc.solution;

import java.util.*;

import static java.util.stream.Collectors.toSet;
import static nl.elbertvw.aoc.util.InputLoader.loadInput;

public class Day6 {

    private static final List<String> INPUT = loadInput("input/input6");

    public static String solveFirstProblem() {
        Set<Vertex> vertices = findVerticesInInput();
        while (true) {
            if (vertices.size() == 1) {
                return "" + vertices.iterator().next().getId();
            }

            Set<Vertex> outerVertices = vertices.stream()
                    .filter(v -> v.getNeighbors().size() < 4)
                    .collect(toSet());

            outerVertices.forEach(Vertex::unlinkAll);
            vertices.removeAll(outerVertices);
        }
    }

    public static String solveSecondProblem() {
        return "";
    }

    private static Set<Vertex> findVerticesInInput() {
        Set<Vertex> vertices = new HashSet<>();
        for (String line : INPUT) {
            String[] parts = line.split("-");
            int currentId = Integer.parseInt(parts[0]);
            Vertex current = getOrAddVertex(currentId, vertices);
            vertices.add(current);

            Set<Integer> linkedIds = Arrays.stream(parts[1].split(","))
                    .mapToInt(Integer::parseInt)
                    .boxed()
                    .collect(toSet());

            for (Integer linkedId : linkedIds) {
                Vertex neighbor = getOrAddVertex(linkedId, vertices);
                current.link(neighbor);
            }
        }
        return vertices;
    }

    private static Vertex getOrAddVertex(Integer id, Set<Vertex> vertices) {
        return vertices.stream()
                .filter(v -> v.getId() == id)
                .findFirst()
                .orElseGet(() -> {
                    Vertex newVertex = new Vertex(id);
                    vertices.add(newVertex);
                    return newVertex;
                });
    }

    public static class Vertex {

        private final int id;
        private final Set<Vertex> neighbors;

        public Vertex(int id) {
            this.id = id;
            this.neighbors = new HashSet<>();
        }

        public int getId() {
            return this.id;
        }

        public Set<Vertex> getNeighbors() {
            return this.neighbors;
        }

        public void link(Vertex vertex) {
            if (!this.neighbors.contains(vertex)) {
                this.neighbors.add(vertex);
                vertex.link(this);
            }
        }

        public void unlink(Vertex vertex) {
            this.neighbors.remove(vertex);
        }

        public void unlinkAll() {
            for (Vertex neighbor : this.neighbors) {
                neighbor.unlink(this);
            }
            this.neighbors.clear();
        }
    }
}

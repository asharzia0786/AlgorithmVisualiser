package com.javafx.semesterproject.algorithms;

import com.javafx.semesterproject.model.*;

import java.util.*;

public class BFS {

    public static PathResult search(Grid grid, Node start, Node goal) {

        Queue<Node> frontier = new LinkedList<>();
        Set<Node> visitedSet = new HashSet<>();
        List<Node> visitedOrder = new ArrayList<>();

        frontier.add(start);
        visitedSet.add(start);

        while (!frontier.isEmpty()) {

            Node current = frontier.poll();
            visitedOrder.add(current);

            if (current == goal) {
                return new PathResult(visitedOrder, buildPath(current), true);
            }

            for (Node neighbor : grid.getNeighbors(current)) {
                if (!visitedSet.contains(neighbor)) {
                    visitedSet.add(neighbor);
                    neighbor.parent = current;
                    frontier.add(neighbor);
                }
            }
        }

        return new PathResult(visitedOrder, new ArrayList<>(), false);
    }

    private static List<Node> buildPath(Node node) {
        List<Node> path = new ArrayList<>();
        while (node != null) {
            path.add(node);
            node = node.parent;
        }
        Collections.reverse(path);
        return path;
    }
}

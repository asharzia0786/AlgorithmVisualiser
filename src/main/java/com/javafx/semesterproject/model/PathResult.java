package com.javafx.semesterproject.model;

import java.util.List;

public class PathResult {
    public List<Node> visited;
    public List<Node> path;
    public boolean found;

    public PathResult(List<Node> visited, List<Node> path, boolean found) {
        this.visited = visited;
        this.path = path;
        this.found = found;
    }
}

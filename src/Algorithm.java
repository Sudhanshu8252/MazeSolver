import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Algorithm {

    private int searchtime = 100;

    public int getSearchTime() {
        return searchtime;
    }
    public void setSearchTime(int searchtime) {
        this.searchtime = searchtime;
    }

    // Depth First Search (DFS) with path coloring
    public void dfs(Node start) {
        Stack<Node> nodes = new Stack<>();
        Map<Node, Node> prev = new HashMap<>(); // To store the predecessor of each node
        nodes.push(start);

        while (!nodes.empty()) {
            Node curNode = nodes.pop();

            if (!curNode.isEnd()) {
                curNode.setColor(Color.ORANGE);
                try {
                    Thread.sleep(searchtime);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                curNode.setColor(Color.BLUE);

                for (Node adjacent : curNode.getNeighbours()) {
                    if (!prev.containsKey(adjacent)) { // Only push unvisited nodes
                        nodes.push(adjacent);
                        prev.put(adjacent, curNode); // Track the predecessor
                    }
                }
            } else {
                curNode.setColor(Color.MAGENTA);
                tracePath(prev, curNode); // Call tracePath to color the path
                break;
            }
        }
    }

    // Breadth First Search (BFS) with path coloring
    public void bfs(Node start, Node end, int graphWidth, int graphHeight) {
        Queue<Node> queue = new LinkedList<>();
        Node[][] prev = new Node[graphWidth][graphHeight];

        queue.add(start);
        while (!queue.isEmpty()) {
            Node curNode = queue.poll();
            if (curNode.isEnd()) {
                curNode.setColor(Color.MAGENTA);
                break;
            }

            if (!curNode.isSearched()) {
                curNode.setColor(Color.ORANGE);
                try {
                    Thread.sleep(searchtime);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                curNode.setColor(Color.BLUE);

                for (Node adjacent : curNode.getNeighbours()) {
                    queue.add(adjacent);
                    prev[adjacent.getX()][adjacent.getY()] = curNode;
                }
            }
        }

        shortpath(prev, end);
    }

    // Helper method to trace and color the path in yellow for DFS
    private void tracePath(Map<Node, Node> prev, Node end) {
        Node pathNode = end;
        while (pathNode != null) {
            pathNode.setColor(Color.YELLOW); // Set the path color to yellow
            pathNode = prev.get(pathNode); // Move to the predecessor node
            try {
                Thread.sleep(searchtime);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Helper method to trace and color the shortest path in yellow for BFS
    private void shortpath(Node[][] prev, Node end) {
        Node pathConstructor = end;
        while (pathConstructor != null) {
            pathConstructor = prev[pathConstructor.getX()][pathConstructor.getY()];

            if (pathConstructor != null) {
                pathConstructor.setColor(Color.ORANGE);
            }
            try {
                Thread.sleep(searchtime);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

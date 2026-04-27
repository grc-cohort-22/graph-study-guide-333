import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Practice {

  /**
   * Returns the count of vertices with odd values that can be reached from the given starting vertex.
   * The starting vertex is included in the count if its value is odd.
   * If the starting vertex is null, returns 0.
   *
   * Example:
   * Consider a graph where:
   *   5 --> 4
   *   |     |
   *   v     v
   *   8 --> 7 < -- 1
   *   |
   *   v
   *   9
   * 
   * Starting from 5, the odd nodes that can be reached are 5, 7, and 9.
   * Thus, given 5, the number of reachable odd nodes is 3.
   * @param starting the starting vertex (may be null)
   * @return the number of vertices with odd values reachable from the starting vertex
   */
  public static int oddVertices(Vertex<Integer> starting) {
    if (starting == null) return 0;
    Set<Vertex<Integer>> visited = new HashSet<>();
    return dfs(starting, visited);
  }

  private static int dfs(Vertex<Integer> current, Set<Vertex<Integer>> visited) {
    int count = 0;
    if (visited.contains(current)) return count;
    visited.add(current);
    if (current.data%2!=0) count++;
    for (Vertex<Integer> neighbor : current.neighbors) {
      count+=dfs(neighbor, visited);
    }
    return count;
  }

  /**
   * Returns a *sorted* list of all values reachable from the starting vertex (including the starting vertex itself).
   * If duplicate vertex data exists, duplicates should appear in the output.
   * If the starting vertex is null, returns an empty list.
   * They should be sorted in ascending numerical order.
   *
   * Example:
   * Consider a graph where:
   *   5 --> 8
   *   |     |
   *   v     v
   *   8 --> 2 <-- 4
   * When starting from the vertex with value 5, the output should be:
   *   [2, 5, 8, 8]
   *
   * @param starting the starting vertex (may be null)
   * @return a sorted list of all reachable vertex values by 
   */
  public static List<Integer> sortedReachable(Vertex<Integer> starting) {
    if (starting == null) return new ArrayList<>();
    List<Integer> result = new ArrayList<>();
    Set<Vertex<Integer>> visited = new HashSet<>();
    sortedReachable(starting, visited);

    for (Vertex<Integer> vertex : visited) {
      result.add(vertex.data);
    }
    result.sort(null);
    return result;
  }

  private static void sortedReachable(Vertex<Integer> current, Set<Vertex<Integer>> visited) {
    if (current == null || visited.contains(current)) return;
    visited.add(current);
    for (Vertex<Integer> neighbor : current.neighbors) {
      sortedReachable(neighbor, visited);
    }
  }

  /**
   * Returns a sorted list of all values reachable from the given starting vertex in the provided graph.
   * The graph is represented as a map where each key is a vertex and its corresponding value is a set of neighbors.
   * It is assumed that there are no duplicate vertices.
   * If the starting vertex is not present as a key in the map, returns an empty list.
   *
   * @param graph a map representing the graph
   * @param starting the starting vertex value
   * @return a sorted list of all reachable vertex values
   */
  public static List<Integer> sortedReachable(Map<Integer, Set<Integer>> graph, int starting) {
    if (!graph.containsKey(starting)) return new ArrayList<>();
    List<Integer> result = new ArrayList<>();
    Queue<Integer> queue = new LinkedList<>();
    queue.add(starting);
    while (!queue.isEmpty()) {
      int current = queue.poll();
      if (result.contains(current)) continue;
      if(!graph.containsKey(current)) continue;
      for(int neighbor : graph.get(current)) {
        queue.add(neighbor);
      }
    }
    result.sort(null);
    return result;
  }

  /**
   * Returns true if and only if it is possible both to reach v2 from v1 and to reach v1 from v2.
   * A vertex is always considered reachable from itself.
   * If either v1 or v2 is null or if one cannot reach the other, returns false.
   *
   * Example:
   * If v1 and v2 are connected in a cycle, the method should return true.
   * If v1 equals v2, the method should also return true.
   *
   * @param <T> the type of data stored in the vertex
   * @param v1 the starting vertex
   * @param v2 the target vertex
   * @return true if there is a two-way connection between v1 and v2, false otherwise
   */
  public static <T> boolean twoWay(Vertex<T> v1, Vertex<T> v2) {
    if (v1 == null || v2 == null) return false;
    if (v1 == v2) return true;
    Queue<Vertex<T>> v1queue = new LinkedList<>();
    Set<Vertex<T>> v1visited = new HashSet<>();
    v1queue.add(v1);
    boolean v1IsConnected = false;

    Queue<Vertex<T>> v2queue = new LinkedList<>();
    Set<Vertex<T>> v2visited = new HashSet<>();
    v2queue.add(v2);
    boolean v2IsConnected = false;

    while(!v1queue.isEmpty()) {
      Vertex<T> current = v1queue.poll();
      if (v1visited.contains(current)) continue;
      v1visited.add(current);
      for (Vertex<T> neighbor : current.neighbors) {
        if (neighbor == v2) {
          v1IsConnected = true;
          break;
        }
        if (!v1visited.contains(neighbor)) {
          v1queue.add(neighbor);
        }
      }
    }
    while(!v2queue.isEmpty()) {
      Vertex<T> current = v2queue.poll();
      if (v2visited.contains(current)) continue;
      v2visited.add(current);
      for (Vertex<T> neighbor : current.neighbors) {
        if (neighbor == v1) {
          v2IsConnected = true;
          break;
        }
        if (!v2visited.contains(neighbor)) {
          v2queue.add(neighbor);
        }
      }
    }
    return (v1IsConnected && v2IsConnected);
  }

  /**
   * Returns whether there exists a path from the starting to ending vertex that includes only positive values.
   * 
   * The graph is represented as a map where each key is a vertex and each value is a set of directly reachable neighbor vertices. A vertex is always considered reachable from itself.
   * If the starting or ending vertex is not positive or is not present in the keys of the map, or if no valid path exists,
   * returns false.
   *
   * @param graph a map representing the graph
   * @param starting the starting vertex value
   * @param ending the ending vertex value
   * @return whether there exists a valid positive path from starting to ending
   */
  public static boolean positivePathExists(Map<Integer, Set<Integer>> graph, int starting, int ending) {
    if (starting <= 0 || !graph.containsKey(starting)) return false;
    Queue<Integer> queue = new LinkedList<>();
    Set<Integer> visited = new HashSet<>();
    queue.add(starting);

    while (!queue.isEmpty()) {
      int current = queue.poll();
      if (current == ending) return true;
      if (visited.contains(current)) continue;
      visited.add(current);
      if (!graph.containsKey(current)) continue;
      for (int neighbor : graph.get(current)) {
        if (neighbor>0) queue.add(neighbor);
      }
    }
    return false;
  }

  /**
   * Returns true if a professional has anyone in their extended network (reachable through any number of links)
   * that works for the given company. The search includes the professional themself.
   * If the professional is null, returns false.
   *
   * @param person the professional to start the search from (may be null)
   * @param companyName the name of the company to check for employment
   * @return true if a person in the extended network works at the specified company, false otherwise
   */
  public static boolean hasExtendedConnectionAtCompany(Professional person, String companyName) {
    if (person == null) return false;
    Queue<Professional> queue = new LinkedList<>();
    Set<Professional> visited = new HashSet<>();
    queue.add(person);

    while (!queue.isEmpty()) {
      Professional current = queue.poll();
      if (companyName.equals(current.getCompany())) return true;
      for (Professional contact : current.getConnections()) {
        if (!visited.contains(contact)) queue.add(contact);
      }

      visited.add(current);
    }

    return false;
  }

  /**
   * Returns a list of possible next moves starting from a given position.
   * 
   * Starting from current, which is a [row, column] location, a player can move 
   * by one according to the directions provided.
   * 
   * The directions are given as a 2D array, where each inner array is a [row, column]
   * pair that describes a move. For example, if given the below array it would be possible
   * to move to the right, up, down, or down/left diagonally.
   * {
   *  {0, 1},  // Right
   *  {-1, 0}, // Up
   *  {1, 0},  // Down
   *  {1, -1}  // Down/left diagonal
   * }
   * 
   * However, the player can not move off the edge of the board, or onto any 
   * location that has an 'X' (capital X).
   * 
   * The possible moves are returned as a List of [row, column] pairs. The List
   * can be in any order.
   * 
   * Example:
   * 
   * board: 
   * {
   *  {' ', ' ', 'X'},
   *  {'X', ' ', ' '},
   *  {' ', ' ', ' '}
   * }
   * 
   * current:
   * {1, 2}
   * 
   * directions:
   * {
   *  {0, 1},  // Right
   *  {-1, 0}, // Up
   *  {1, 0},  // Down
   *  {1, -1}  // Down/left diagonal
   * }
   * 
   * expected output (order of list is unimportant):
   * [{2, 2}, {2, 1}]
   * 
   * Explanation:
   * The player starts at {1, 2}.
   * The four directions the player might have to go are right, up, down, and down/left (based on the directions array).
   * They cannot go right because that would go off the edge of the board.
   * They cannot go up because there is an X.
   * They can go down.
   * They can go down/left.
   * The resultant list has the two possible positions.
   * 
   * 
   * You can assume the board is rectangular.
   * You can assume valid input (no nulls, properly sized arrays, current is in-bounds,
   * directions only move 1 square, any row/column pairs are arrays of length 2,
   * directions are unique).
   * 
   * If there are no possible moves, the method returns an empty list.
   * 
   * @param board a rectangular array where 'X' represent an impassible location
   * @param current the [row, column] starting position of the player
   * @param directions an array of [row, column] possible directions
   * @return an unsorted list of next moves
   */
  public static List<int[]> nextMoves(char[][] board, int[] current, int[][] directions) {
    List<int[]> moves = new ArrayList<>();
    for (int[] direction : directions) {
      int newRow = current[0] + direction[0];
      int newCol = current[1] + direction[1];
      if (newRow < 0 || newRow >= board.length || newCol < 0 || newCol >= board[0].length) continue;
      if (board[newRow][newCol] != 'X') {
        moves.add(new int[]{newRow, newCol});
      }
    }
    return moves;
  }
}

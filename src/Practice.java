import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Collections;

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

    return oddVertices(starting, visited);
  }

  private static int oddVertices(Vertex<Integer> curr, Set<Vertex<Integer>> visited) {
    if (visited.contains(curr)) return 0;

    visited.add(curr);

    int count = curr.data % 2 != 0 ? 1 : 0;

    for (Vertex<Integer> neighbor : curr.neighbors) {
      count += oddVertices(neighbor, visited);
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

    List<Integer> res = new ArrayList<>();

    Set<Vertex<Integer>> visited = new HashSet<>();

    dfs(starting, visited, res);

    Collections.sort(res);

    return res;
  }

  private static void dfs(Vertex<Integer> curr, Set<Vertex<Integer>> visited, List<Integer> res) {
    if (visited.contains(curr)) return;

    visited.add(curr);
    res.add(curr.data);

    for (Vertex<Integer> next : curr.neighbors) {
      dfs(next, visited, res);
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

    List<Integer> res = new ArrayList<>();

    Set<Integer> visited = new HashSet<>();

    dfsHelper(starting, graph, visited, res);

    Collections.sort(res);

    return res;
  }

  private static void dfsHelper(int curr, Map<Integer, Set<Integer>> graph, Set<Integer> visited, List<Integer> res) {
    if (visited.contains(curr)) return;

    visited.add(curr);
    res.add(curr);

    Set<Integer> neighbors = graph.get(curr);
    if (neighbors == null) return;

    for (int next : neighbors) {
      dfsHelper(next, graph, visited, res);
    }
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

    Set<Vertex<T>> visitedA = new HashSet<>();
    boolean v1ToV2 = dfs(v1, v2, visitedA);

    Set<Vertex<T>> visitedB = new HashSet<>();
    boolean v2ToV1 = dfs(v2, v1, visitedB);

    return v1ToV2 && v2ToV1;
  }

  private static <T> boolean dfs(Vertex<T> current, Vertex<T> target, Set<Vertex<T>> visited) {
    if (current == target) return true;

    visited.add(current);

    for (Vertex<T> neighbor : current.neighbors) {
      if (!visited.contains(neighbor)) {
        if (dfs(neighbor, target, visited)) return true;
      }
    }
    return false;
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
    if (!graph.containsKey(starting) || !graph.containsKey(ending)) return false;

    if (starting <= 0 || ending <= 0) return false;

    if (starting == ending) return true;

    Set<Integer> visited = new HashSet<>();

    return dfs(graph, starting, ending, visited);
  }

  private static boolean dfs(Map<Integer, Set<Integer>> graph, int current, int ending, Set<Integer> visited) {
    if (current == ending) return true;

    if (visited.contains(current)) return false;

    visited.add(current);

    for (int neighbor : graph.get(current)) {
      if (neighbor <= 0) continue;

      if (visited.contains(neighbor)) continue;

      if (dfs(graph, neighbor, ending, visited)) return true;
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

    Set<Professional> visited = new HashSet<>();

    return dfs(person, companyName, visited);
  }

  private static boolean dfs(Professional person, String companyName, Set<Professional> visited) {
    if (person.getCompany().equals(companyName)) return true;

    if (visited.contains(person)) return false;

    visited.add(person);

    for (Professional coworker : person.getConnections()) {
      if (dfs(coworker, companyName, visited)) return true;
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
    List<int[]> res = new ArrayList<>();

    int row = current[0];
    int col = current[1];

    for (int[] direction : directions) {
      int dr = direction[0];
      int dc = direction[1];

      int newRow = row + dr;
      int newCol = col + dc;

      if (newRow < 0 || newRow >= board.length || newCol < 0 || newCol >= board[0].length) {
        continue;
      }

      if (board[newRow][newCol] == 'X') {
        continue;
      }

      res.add(new int[]{newRow, newCol});
    }
    return res;
  }
}
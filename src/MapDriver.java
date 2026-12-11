import java.util.Scanner;
public class MapDriver {
   public static Node find(Node current, String name) {
    if (current == null) return null;
    if (current.visited) return null;
    current.visited = true;
    if (current.name.equals(name)) return current;
    for (Node neighbor : current.neighbors) {
        Node result = find(neighbor, name);
        if (result != null) return result;
    }
    return null;
}

    public static void clearVisited(Node current) {
       if (current == null) return;
       if (!current.visited) return;
       current.visited = false;
       for (Node neighbor : current.neighbors) {
          clearVisited(neighbor);
       }
    }

    public static Node build(MAP map) {
        Node start = null;
        while (map.hasNext()) {
            Scanner scanner = new Scanner(System.in);
            String firstName = scanner.nextLine();
            String secondName = scanner.nextLine();

            // TODO 4: Connect both regions, using one Node object per region.
            Node first = null;
            Node second = null;

            if (start == null) start = first;
        }
        return start;
    }

    public static void printColors(Node current) {
        // TODO 5: Use recursion to print each region once: name: color -> neighbors.
    }

    /** Supplied driver. Complete only the numbered TODOs above and in Solver.java. */
    public static void main(String[] args) {
        try {
            if (args.length != 2 || (!args[0].equals("build") && !args[0].equals("four")))
                throw new IllegalArgumentException("Usage: ./run.sh build|four maps/practice.txt");
            MAP map = new MAP(args[1]);
            Node start = build(map);
            boolean solved = true;
            if (args[0].equals("four")) solved = Solver.fourColor(start);
            clearVisited(start);
            printColors(start);
            clearVisited(start);
            if (!solved) System.err.println("Solver returned false.");
        } catch (StackOverflowError ex) {
            fail("A recursive method did not stop. Check base cases and visit marks.");
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }
    private static void fail(String message) {
        System.err.println("STOPPED: " + message);
        System.err.println("Fix the problem, then run again.");
        System.exit(1);
    }
}

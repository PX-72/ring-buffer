import java.util.Scanner;

/**
 * Interactive demo application for learning about Ring Buffers.
 *
 * This program demonstrates:
 * 1. Basic add/remove operations
 * 2. The wrap-around behavior
 * 3. Overwriting when the buffer is full
 * 4. An interactive mode to experiment yourself
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    RING BUFFER DEMO                    ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();

        // Run automated demos first
        demo1_BasicOperations();
        demo2_WrapAround();
        demo3_Overwriting();

        // Then offer interactive mode
        interactiveMode();
    }

    /**
     * Demo 1: Basic add and remove operations
     */
    private static void demo1_BasicOperations() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("DEMO 1: Basic Operations");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // Create a buffer with capacity 5
        RingBuffer<String> buffer = new RingBuffer<>(5);

        System.out.println("Created a new RingBuffer with capacity 5");
        System.out.println("Initial state: " + buffer);
        System.out.println();

        // Add some elements
        System.out.println("Adding elements: A, B, C");
        buffer.add("A");
        System.out.println("After add(A): " + buffer);
        buffer.add("B");
        System.out.println("After add(B): " + buffer);
        buffer.add("C");
        System.out.println("After add(C): " + buffer);
        System.out.println();

        // Peek at the front
        System.out.println("peek() returns: " + buffer.peek() + " (oldest element, not removed)");
        System.out.println();

        // Remove elements
        System.out.println("Removing elements (FIFO order):");
        System.out.println("remove() returns: " + buffer.remove());
        System.out.println("After remove: " + buffer);
        System.out.println("remove() returns: " + buffer.remove());
        System.out.println("After remove: " + buffer);
        System.out.println();

        System.out.println("Notice: head moved forward as we removed elements!");
        System.out.println();
        pause();
    }

    /**
     * Demo 2: Demonstrates the wrap-around behavior
     */
    private static void demo2_WrapAround() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("DEMO 2: Wrap-Around Behavior");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("The 'ring' in ring buffer comes from wrapping around!");
        System.out.println("When tail reaches the end, it wraps to index 0.");
        System.out.println();

        RingBuffer<Integer> buffer = new RingBuffer<>(4);

        // Fill it up
        System.out.println("Filling buffer with 4 elements (capacity = 4):");
        for (int i = 1; i <= 4; i++) {
            buffer.add(i);
            System.out.println("After add(" + i + "): " + buffer);
        }
        System.out.println();

        // Remove 2 elements
        System.out.println("Removing 2 elements to make room:");
        buffer.remove();
        System.out.println("After remove: " + buffer);
        buffer.remove();
        System.out.println("After remove: " + buffer);
        System.out.println();

        // Add 2 more - watch the tail wrap around!
        System.out.println("Adding 2 more elements - watch tail wrap around to index 0:");
        buffer.add(5);
        System.out.println("After add(5): " + buffer);
        buffer.add(6);
        System.out.println("After add(6): " + buffer);
        System.out.println();

        System.out.println("The tail wrapped from index 3 back to indices 0 and 1!");
        System.out.println("This is the CIRCULAR nature of the ring buffer.");
        System.out.println();
        pause();
    }

    /**
     * Demo 3: Shows overwriting behavior when buffer is full
     */
    private static void demo3_Overwriting() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("DEMO 3: Overwriting Old Elements");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("When the buffer is full and we add a new element,");
        System.out.println("the oldest element gets overwritten.");
        System.out.println();

        RingBuffer<String> buffer = new RingBuffer<>(3);

        // Fill it up
        System.out.println("Filling buffer with X, Y, Z (capacity = 3):");
        buffer.add("X");
        buffer.add("Y");
        buffer.add("Z");
        System.out.println("Buffer is now full: " + buffer);
        System.out.println("isFull() = " + buffer.isFull());
        System.out.println();

        // Add more elements - they will overwrite old ones
        System.out.println("Adding 'NEW1' when buffer is already full:");
        boolean overwritten = buffer.add("NEW1");
        System.out.println("Was an element overwritten? " + overwritten);
        System.out.println("After add(NEW1): " + buffer);
        System.out.println("Notice: 'X' was overwritten, and head moved forward!");
        System.out.println();

        System.out.println("Adding 'NEW2':");
        buffer.add("NEW2");
        System.out.println("After add(NEW2): " + buffer);
        System.out.println("Now 'Y' is gone, replaced by NEW2.");
        System.out.println();

        System.out.println("Current contents (oldest to newest):");
        while (!buffer.isEmpty()) {
            System.out.println("  - " + buffer.remove());
        }
        System.out.println();
        pause();
    }

    /**
     * Interactive mode for hands-on experimentation
     */
    private static void interactiveMode() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("INTERACTIVE MODE");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();
        System.out.println("Now it's your turn! Experiment with the ring buffer.");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        // Let user choose capacity
        System.out.print("Enter buffer capacity (1-10): ");
        int capacity;
        try {
            capacity = Integer.parseInt(scanner.nextLine().trim());
            capacity = Math.max(1, Math.min(10, capacity));  // Clamp to 1-10
        } catch (NumberFormatException e) {
            capacity = 5;
        }

        RingBuffer<String> buffer = new RingBuffer<>(capacity);
        System.out.println();
        System.out.println("Created buffer with capacity " + capacity);
        System.out.println(buffer);
        System.out.println();

        // Command loop
        System.out.println("Commands:");
        System.out.println("  add <value>  - Add a value to the buffer");
        System.out.println("  remove       - Remove the oldest value");
        System.out.println("  peek         - View the oldest value without removing");
        System.out.println("  clear        - Clear the buffer");
        System.out.println("  status       - Show buffer state");
        System.out.println("  quit         - Exit the program");
        System.out.println();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.isEmpty()) {
                continue;
            }

            // Parse command
            String[] parts = input.split("\\s+", 2);
            String command = parts[0];

            switch (command) {
                case "add" -> {
                    if (parts.length < 2) {
                        System.out.println("Usage: add <value>");
                    } else {
                        String value = parts[1];
                        boolean overwritten = buffer.add(value);
                        if (overwritten) {
                            System.out.println("Added '" + value + "' (overwrote oldest element)");
                        } else {
                            System.out.println("Added '" + value + "'");
                        }
                        System.out.println(buffer);
                    }
                }
                case "remove" -> {
                    String removed = buffer.remove();
                    if (removed == null) {
                        System.out.println("Buffer is empty, nothing to remove");
                    } else {
                        System.out.println("Removed: " + removed);
                        System.out.println(buffer);
                    }
                }
                case "peek" -> {
                    String peeked = buffer.peek();
                    if (peeked == null) {
                        System.out.println("Buffer is empty");
                    } else {
                        System.out.println("Oldest element: " + peeked);
                    }
                }
                case "clear" -> {
                    buffer.clear();
                    System.out.println("Buffer cleared");
                    System.out.println(buffer);
                }
                case "status" -> {
                    System.out.println(buffer);
                    System.out.println("  isEmpty: " + buffer.isEmpty());
                    System.out.println("  isFull:  " + buffer.isFull());
                    System.out.println("  size:    " + buffer.size());
                }
                case "quit", "exit", "q" -> {
                    System.out.println();
                    System.out.println("Thanks for learning about ring buffers!");
                    System.out.println("Key takeaways:");
                    System.out.println("  1. Ring buffers have fixed capacity");
                    System.out.println("  2. They use modulo (%) for wrap-around");
                    System.out.println("  3. They're O(1) for add and remove");
                    System.out.println("  4. Great for streaming/buffering scenarios");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Unknown command. Try: add, remove, peek, clear, status, quit");
            }
            System.out.println();
        }
    }

    /**
     * Pauses execution until user presses Enter
     */
    private static void pause() {
        System.out.println("[Press Enter to continue...]");
        try {
            System.in.read();
        } catch (Exception ignored) {
        }
        System.out.println();
    }
}

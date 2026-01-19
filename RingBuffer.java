/**
 * A simple Ring Buffer (Circular Buffer) implementation.
 *
 * What is a Ring Buffer?
 * ----------------------
 * A ring buffer is a fixed-size data structure that uses a single, contiguous block
 * of memory as if it were connected end-to-end (like a ring/circle).
 *
 * Key characteristics:
 * - Fixed capacity (doesn't grow like ArrayList)
 * - FIFO (First-In-First-Out) behavior like a queue
 * - When full, new elements overwrite the oldest ones (in this implementation)
 * - Very efficient: O(1) for add and remove operations
 *
 * Common use cases:
 * - Audio/video streaming buffers
 * - Producer-consumer scenarios
 * - Logging systems with fixed memory
 * - Keyboard input buffers
 *
 * Visual representation (capacity = 5):
 *
 *     [0] [1] [2] [3] [4]    <- array indices
 *      ^           ^
 *     head       tail
 *
 * - 'head' points to the oldest element (next to be removed)
 * - 'tail' points to where the next element will be inserted
 */
public class RingBuffer<T> {

    // The underlying array that stores our elements
    private final Object[] buffer;

    // The maximum number of elements this buffer can hold
    private final int capacity;

    // Points to the oldest element (front of the queue)
    // This is where we READ/REMOVE from
    private int head = 0;

    // Points to the next empty slot (back of the queue)
    // This is where we WRITE/ADD to
    private int tail = 0;

    // Current number of elements in the buffer
    private int size = 0;

    /**
     * Creates a new ring buffer with the specified capacity.
     *
     * @param capacity the maximum number of elements the buffer can hold
     */
    public RingBuffer(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.buffer = new Object[capacity];
    }

    /**
     * Adds an element to the buffer.
     *
     * If the buffer is full, this will overwrite the oldest element.
     * This is a common ring buffer behavior, especially in streaming scenarios.
     *
     * The "wrap-around" magic happens with: tail = (tail + 1) % capacity
     *
     * Example with capacity=5:
     *   tail=4, then (4+1) % 5 = 0  -> wraps back to beginning!
     *   tail=2, then (2+1) % 5 = 3  -> normal increment
     *
     * @param element the element to add
     * @return true if an old element was overwritten, false otherwise
     */
    public boolean add(T element) {
        boolean overwritten = false;

        // If buffer is full, we're about to overwrite the oldest element
        if (isFull()) {
            // Move head forward since we're overwriting its element
            head = (head + 1) % capacity;
            overwritten = true;
        } else {
            // Buffer not full, so we're adding a new element
            size++;
        }

        // Place the element at the tail position
        buffer[tail] = element;

        // Move tail to the next position (with wrap-around)
        // This is the KEY operation that makes it "circular"
        tail = (tail + 1) % capacity;

        return overwritten;
    }

    /**
     * Removes and returns the oldest element from the buffer.
     *
     * @return the oldest element, or null if the buffer is empty
     */
    @SuppressWarnings("unchecked")
    public T remove() {
        if (isEmpty()) {
            return null;
        }

        // Get the element at head (the oldest element)
        T element = (T) buffer[head];

        // Clear the slot (helps with garbage collection)
        buffer[head] = null;

        // Move head to the next position (with wrap-around)
        head = (head + 1) % capacity;

        // Decrease the count
        size--;

        return element;
    }

    /**
     * Returns the oldest element without removing it.
     *
     * @return the oldest element, or null if the buffer is empty
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return (T) buffer[head];
    }

    /**
     * Checks if the buffer is empty.
     *
     * @return true if no elements are in the buffer
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Checks if the buffer is full.
     *
     * @return true if the buffer has reached its capacity
     */
    public boolean isFull() {
        return size == capacity;
    }

    /**
     * Returns the current number of elements in the buffer.
     *
     * @return the number of elements
     */
    public int size() {
        return size;
    }

    /**
     * Returns the maximum capacity of the buffer.
     *
     * @return the capacity
     */
    public int capacity() {
        return capacity;
    }

    /**
     * Clears all elements from the buffer.
     */
    public void clear() {
        // Clear all slots
        for (int i = 0; i < capacity; i++) {
            buffer[i] = null;
        }
        head = 0;
        tail = 0;
        size = 0;
    }

    /**
     * Returns a string representation showing the buffer state.
     * This is useful for debugging and understanding how the buffer works.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RingBuffer[capacity=").append(capacity);
        sb.append(", size=").append(size);
        sb.append(", head=").append(head);
        sb.append(", tail=").append(tail);
        sb.append(", contents=");

        // Show the raw array with markers for head (H) and tail (T)
        sb.append("[");
        for (int i = 0; i < capacity; i++) {
            if (i > 0) sb.append(", ");

            // Show position markers
            if (i == head && i == tail) {
                sb.append("HT:");  // Head and Tail at same position
            } else if (i == head) {
                sb.append("H:");   // Head position
            } else if (i == tail) {
                sb.append("T:");   // Tail position
            }

            // Show the value (or underscore for empty)
            sb.append(buffer[i] != null ? buffer[i] : "_");
        }
        sb.append("]]");

        return sb.toString();
    }
}

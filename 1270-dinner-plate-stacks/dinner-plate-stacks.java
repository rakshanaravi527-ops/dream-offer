import java.util.*;

class DinnerPlates {
    private final int capacity;
    private final List<Deque<Integer>> stacks;
    private final PriorityQueue<Integer> available;

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
        this.stacks = new ArrayList<>();
        this.available = new PriorityQueue<>();
    }

    public void push(int val) {
        while (!available.isEmpty() &&
               (available.peek() >= stacks.size() || stacks.get(available.peek()).size() == capacity)) {
            available.poll();
        }

        if (!available.isEmpty()) {
            int idx = available.peek();
            Deque<Integer> target = stacks.get(idx);
            target.push(val);
            if (target.size() == capacity) {
                available.poll();
            }
        } else {
            Deque<Integer> nextStack = new ArrayDeque<>();
            nextStack.push(val);
            stacks.add(nextStack);
            if (capacity > 1) {
                available.offer(stacks.size() - 1);
            }
        }
    }

    public int pop() {
        trimEmptyTail();
        if (stacks.isEmpty()) {
            return -1;
        }

        int lastIdx = stacks.size() - 1;
        Deque<Integer> lastStack = stacks.get(lastIdx);
        int val = lastStack.pop();
        available.offer(lastIdx);
        trimEmptyTail();
        return val;
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        if (index == stacks.size() - 1) {
            return pop();
        }

        int val = stacks.get(index).pop();
        available.offer(index);
        return val;
    }

    private void trimEmptyTail() {
        while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
            stacks.remove(stacks.size() - 1);
        }
    }
}
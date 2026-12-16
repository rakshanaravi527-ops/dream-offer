import java.util.PriorityQueue;

class SeatManager {
    private int nextAvailable;
    private PriorityQueue<Integer> unreservedSeats;

    public SeatManager(int n) {
        this.nextAvailable = 1;
        this.unreservedSeats = new PriorityQueue<>();
    }
    
    public int reserve() {
        if (!unreservedSeats.isEmpty()) {
            return unreservedSeats.poll();
        }
        return nextAvailable++;
    }
    
    public void unreserve(int seatNumber) {
        unreservedSeats.offer(seatNumber);
    }
}
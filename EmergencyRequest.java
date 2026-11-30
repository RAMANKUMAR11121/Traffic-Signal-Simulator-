public class EmergencyRequest implements Comparable<EmergencyRequest> {
    private String road;
    private String vehicleType;
    private int priority;
    private long arrivalTime;

    public EmergencyRequest(String road, String vehicleType, int priority) {
        this.road = road;
        this.vehicleType = vehicleType;
        this.priority = priority;
        this.arrivalTime = System.currentTimeMillis();
    }

    public String getRoad() {
        return road;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getPriority() {
        return priority;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public int compareTo(EmergencyRequest other) {
        // Higher priority number comes first
        if (this.priority != other.priority) {
            return Integer.compare(other.priority, this.priority);
        }

        // If priority is same, earlier request comes first
        return Long.compare(this.arrivalTime, other.arrivalTime);
    }

    @Override
    public String toString() {
        return vehicleType + " from " + road + " (Priority: " + priority + ")";
    }
}
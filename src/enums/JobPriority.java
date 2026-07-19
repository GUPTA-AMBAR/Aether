package enums;
public enum JobPriority {

    HIGH(3),
    MEDIUM(2),
    LOW(1);

    private final int priority;

    JobPriority(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

}
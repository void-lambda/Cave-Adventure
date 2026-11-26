public class Event {
    private String description;
    private String action1;
    private String action2;
    private String action3;
    private int escapeChance;  // from 0 to 100

    public Event(String description, String action1, String action2, String action3, int escapeChance) {
        this.description = description;
        this.action1 = action1;
        this.action2 = action2;
        this.action3 = action3;
        this.escapeChance = escapeChance;
    }

    public String getDescription() {return description;};
    public String getAction1() {return action1;};
    public String getAction2() {return action2;};
    public String getAction3() {return action3;};
    public int getEscapeChance() {return escapeChance;};
}

public class Door {
    private String description;
    private Room destination;

    public Door(Room destination, String description) {
        this.destination = destination;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public Room getDestination() {
        return destination;
    }
}

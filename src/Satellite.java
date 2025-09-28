public class Satellite {
    private String orientation;
    private boolean panelsActive;
    private int dataCollected;

    public Satellite() {
        this.orientation = "North";
        this.panelsActive = false;
        this.dataCollected = 0;
    }

    public void rotate(String direction) {
        this.orientation = direction;
        System.out.println("Satellite rotated to " + orientation);
    }

    public void activatePanels() {
        this.panelsActive = true;
        System.out.println("Solar panels activated.");
    }

    public void deactivatePanels() {
        this.panelsActive = false;
        System.out.println("Solar panels deactivated.");
    }

    public void collectData() {
        if (panelsActive) {
            this.dataCollected += 10;
            System.out.println("Data collected. Total: " + dataCollected);
        } else {
            System.out.println("Cannot collect data. Panels are inactive.");
        }
    }

    public void printStatus() {
        System.out.println("=== Satellite Status Report ===");
        System.out.println("Orientation: " + orientation);
        System.out.println("Solar Panels: " + (panelsActive ? "Active" : "Inactive"));
        System.out.println("Data Collected: " + dataCollected);
    }
}

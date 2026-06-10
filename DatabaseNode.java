public class DatabaseNode extends CloudResource {
    private int storageCapacityGb;

    public DatabaseNode(String resourceId, int storageCapacityGb) {
        super(resourceId);
        this.storageCapacityGb = storageCapacityGb;
    }

    public int getStorageCapacityGb() {
        return this.storageCapacityGb;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Reserving " + gigabytes + " GB RAM for database indexing.");
    }

    @Override
    public String generateHealthReport() {
        if (this.isActive) {
            return "DB status: Online and replication active.";
        }
        return "DB status: Offline.";
    }

    @Override
    public int getUptime() {
        return 48;
    }
}

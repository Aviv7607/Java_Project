public class ComputeNode extends CloudResource {
    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    public int getCpuCores() {
        return this.cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    @Override
    public String generateHealthReport() {
        if (this.isActive) {
            return "Healthy";
        }
        return "Offline";
    }

    @Override
    public int getUptime() {
        return 24;
    }
}

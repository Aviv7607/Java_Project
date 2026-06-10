public class Main {
    public static void main(String[] args) {
        // 1. Call DatacenterConfig.printSop().
        DatacenterConfig.printSop();
        System.out.println(); // Space for cleaner output

        // 2. Instantiate a ComputeNode and a DatabaseNode.
        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("D-01", 500);

        // 3. Call togglePower() on both nodes.
        node1.togglePower();
        node2.togglePower();

        // 4. Call allocateMemory(32) on both nodes.
        node1.allocateMemory(32);
        node2.allocateMemory(32);

        // 5. Print the results of generateHealthReport() for both.
        System.out.println("Health Report for " + node1.resourceId + ": " + node1.generateHealthReport());
        System.out.println("Health Report for " + node2.resourceId + ": " + node2.generateHealthReport());
    }
}

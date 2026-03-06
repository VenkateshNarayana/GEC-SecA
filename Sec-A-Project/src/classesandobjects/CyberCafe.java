package classesandobjects;

public class CyberCafe {
    private static int instanceCount;
    private static final int MAX_CAPACITY = 5;
    private static String[] system = new String[MAX_CAPACITY];

    public static void allocate(String userName) {
        // check for current availability
        if (instanceCount >= MAX_CAPACITY) {
            System.out.println("warning!!system is full");
            return;
        }
        system[instanceCount] = userName;
        instanceCount++;
        System.out.println(userName + " has been allocated System" + instanceCount);
    }

    public static void logOff() {
        instanceCount--;
        system[instanceCount] = null;
    }

    public static void showSystemAvailability() {
        for (int i = 0; i < MAX_CAPACITY; i++) {
            System.out.println("System" + (i + 1) + " allocated to " + system[i]);
        }
    }

    public static void main(String[] args) {
        CyberCafe ccObj1 = new CyberCafe();
        ccObj1.allocate("Ramesh");
        CyberCafe.allocate("Jitin");
        CyberCafe.allocate("Raut");
        CyberCafe.allocate("Keerti");

        CyberCafe.allocate("Swain");
        CyberCafe.allocate("Mayank");

        CyberCafe.showSystemAvailability();
        CyberCafe.allocate("Lalit");// 6th user
        CyberCafe.logOff();
        CyberCafe.showSystemAvailability();
        CyberCafe.allocate("Lalit");// 6th user
        CyberCafe.showSystemAvailability();
    }
}

public class CyberCafeWithUser {
    private static int instanceCount;
    private static final int MAX_CAPACITY = 5;
    private static String[] system = new String[MAX_CAPACITY];
    private String userName;
    private static String[] userQ = new String[2 * MAX_CAPACITY];

    private static byte front = 0;
    private static byte rear = 0;

    public CyberCafeWithUser() {
        this.userName = "Not Specified";
    }

    public CyberCafeWithUser(String userName) {
        this.userName = userName;
    }

    private void allocate(String user) {
        // check if user is already alloted any system
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (system[i] == user) {
                System.out.println(
                        user + " has already been alloted System" + (i + 1) + ".Logoff to reallocate.");
                return;
            }
        }
        // check for availability and then allocate
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (system[i] == null) {
                system[i] = user;
                instanceCount++;
                System.out.println(user + " -> System" + (i + 1) + " alloted successfully.");
                dequeue();
                return;
            }
        }
    }

    private void enqueue(String user) {
        userQ[rear++] = user; // add from rear
        System.out.println(user + " sent to Queue,Position:" + (rear));
        showQ();
    }

    private void dequeue() {
        for (int i = 0; i < rear; i++) {
            userQ[i] = userQ[i + 1]; // remove from front ,left shifting
        }
        rear--;// dequeue
    }

    public void showQ() {
        if (rear == front) {
            System.out.println("User Q is empty");
            return;
        }
        System.out.printf("\nUser Q[");
        for (int i = front; i < rear; i++) {
            System.out.printf(userQ[i] + "->");
        }
        System.out.printf("]\n");
    }

    public void allocate() {
        // check for current availability
        if (instanceCount >= MAX_CAPACITY) {
            System.out.println(
                    "warning!!All systems are occupied," + this.userName + " could not be allocated a system.");
            enqueue(this.userName);
            return;
        }
        // check if user is already alloted any system
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (system[i] == this.userName) {
                System.out.println(
                        this.userName + " has already been alloted System" + (i + 1) + ".Logoff to reallocate.");
                return;
            }
        }
        // check for availability and then allocate
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (system[i] == null) {
                system[i] = this.userName;
                instanceCount++;
                System.out.println(this.userName + " -> System" + (i + 1) + " alloted successfully.");
                return;
            }
        }
    }

    public void logOff() {
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (system[i] == this.userName) {
                system[i] = null;
                instanceCount--;
                System.out.println(this.userName + " has logged off successfully from System" + (i + 1));
                // check if anyone is waiting in the user queue for the system allocation
                if (userQ[front] != null) {
                    allocate(userQ[front]);
                }
                showQ();
            }
        }
    }

    public static void showSystemAvailability() {
        for (int i = 0; i < MAX_CAPACITY; i++) {
            System.out.println("System" + (i + 1) + " allocated to " + system[i]);
        }
    }

    public static void main(String[] args) {
        CyberCafeWithUser ccObj1 = new CyberCafeWithUser("Ramesh");
        CyberCafeWithUser ccObj2 = new CyberCafeWithUser("Jitin");
        CyberCafeWithUser ccObj3 = new CyberCafeWithUser("Mayank");
        CyberCafeWithUser ccObj4 = new CyberCafeWithUser("Keerti");
        CyberCafeWithUser ccObj5 = new CyberCafeWithUser("Swain");
        ccObj1.allocate();
        // showSystemAvailability();
        ccObj2.allocate();
        // showSystemAvailability();
        ccObj3.allocate();
        // showSystemAvailability();
        ccObj4.allocate();
        // showSystemAvailability();
        ccObj4.allocate();
        // showSystemAvailability();
        ccObj5.allocate();
        showSystemAvailability();

        CyberCafeWithUser ccObj6 = new CyberCafeWithUser("Lalit");
        CyberCafeWithUser ccObj7 = new CyberCafeWithUser("Harish");
        CyberCafeWithUser ccObj8 = new CyberCafeWithUser("Smriti");
        ccObj6.allocate();// 6th user
        showSystemAvailability();
        ccObj7.allocate();// 7th user
        ccObj8.allocate();// 8th user
        ccObj4.logOff();
        showSystemAvailability();
        ccObj6.allocate();// 6th user retry after logoff
        showSystemAvailability();
        ccObj6.logOff();
        showSystemAvailability();
        ccObj3.logOff();
        showSystemAvailability();
        ccObj2.logOff();
        showSystemAvailability();
        ccObj1.logOff();
        showSystemAvailability();

    }
}

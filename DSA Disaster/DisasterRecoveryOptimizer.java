import java.util.Scanner;

/*
 * Disaster Recovery Phase Optimizer
 * Using DSA Concepts:
 * - Linked List
 * - Searching
 * - Sorting
 * - Time Complexity
 */

class TaskNode {

    String taskName;
    int priority;   // Lower number = Higher priority
    String status;

    TaskNode next;

    // Constructor
    TaskNode(String taskName, int priority, String status) {
        this.taskName = taskName;
        this.priority = priority;
        this.status = status;
        this.next = null;
    }
}

class TaskLinkedList {

    TaskNode head;

    // -------------------------------
    // INSERT TASK (Linked List)
    // Time Complexity: O(n)
    // -------------------------------
    void addTask(String name, int priority, String status) {

        TaskNode newNode = new TaskNode(name, priority, status);

        if (head == null) {
            head = newNode;
        } else {

            TaskNode temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Task Added Successfully!");
    }

    // -------------------------------
    // DISPLAY TASKS
    // Time Complexity: O(n)
    // -------------------------------
    void displayTasks() {

        if (head == null) {
            System.out.println("No Tasks Available!");
            return;
        }

        TaskNode temp = head;

        System.out.println("\n---- Recovery Tasks ----");

        while (temp != null) {

            System.out.println("Task: " + temp.taskName +
                    " | Priority: " + temp.priority +
                    " | Status: " + temp.status);

            temp = temp.next;
        }
    }

    // -------------------------------
    // SEARCH TASK (Linear Search)
    // Time Complexity: O(n)
    // -------------------------------
    void searchTask(String name) {

        TaskNode temp = head;
        boolean found = false;

        while (temp != null) {

            if (temp.taskName.equalsIgnoreCase(name)) {

                System.out.println("\nTask Found!");
                System.out.println("Name: " + temp.taskName);
                System.out.println("Priority: " + temp.priority);
                System.out.println("Status: " + temp.status);

                found = true;
                break;
            }

            temp = temp.next;
        }

        if (!found) {
            System.out.println("Task Not Found!");
        }
    }

    // -------------------------------
    // SORT TASKS BY PRIORITY (Bubble Sort)
    // Time Complexity: O(n^2)
    // -------------------------------
    void sortByPriority() {

        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;

        do {

            swapped = false;
            TaskNode current = head;

            while (current.next != null) {

                if (current.priority > current.next.priority) {

                    // Swap Data
                    String tempName = current.taskName;
                    int tempPriority = current.priority;
                    String tempStatus = current.status;

                    current.taskName = current.next.taskName;
                    current.priority = current.next.priority;
                    current.status = current.next.status;

                    current.next.taskName = tempName;
                    current.next.priority = tempPriority;
                    current.next.status = tempStatus;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);

        System.out.println("Tasks Sorted by Priority!");
    }

}

public class DisasterRecoveryOptimizer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskLinkedList taskList = new TaskLinkedList();

        int choice;

        do {

            System.out.println("\n==== Disaster Recovery Phase Optimizer ====");
            System.out.println("1. Add Recovery Task");
            System.out.println("2. Display All Tasks");
            System.out.println("3. Search Task");
            System.out.println("4. Sort Tasks by Priority");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Priority (1 = High): ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    taskList.addTask(name, priority, status);
                    break;

                case 2:

                    taskList.displayTasks();
                    break;

                case 3:

                    System.out.print("Enter Task Name to Search: ");
                    String searchName = sc.nextLine();

                    taskList.searchTask(searchName);
                    break;

                case 4:

                    taskList.sortByPriority();
                    break;

                case 5:

                    System.out.println("Exiting System...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

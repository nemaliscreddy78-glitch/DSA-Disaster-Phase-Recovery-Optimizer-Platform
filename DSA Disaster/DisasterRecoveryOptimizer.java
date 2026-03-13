import java.util.Scanner;
// Node class for Linked List
class TaskNode {

    String taskName;
    int priority;
    String status;

    TaskNode next;

    TaskNode(String taskName, int priority, String status) {
        this.taskName = taskName;
        this.priority = priority;
        this.status = status;
        next = null;
    }
}


// STACK IMPLEMENTATION
class TaskStack {

    TaskNode top;

    void push(String name, int priority, String status) {

        TaskNode newNode = new TaskNode(name, priority, status);

        newNode.next = top;
        top = newNode;

        System.out.println("Task pushed into Stack");
    }

    void pop() {

        if (top == null) {
            System.out.println("Stack Empty");
            return;
        }

        System.out.println("Removed Task: " + top.taskName);
        top = top.next;
    }
}


// QUEUE IMPLEMENTATION
class TaskQueue {

    TaskNode front, rear;

    void enqueue(String name, int priority, String status) {

        TaskNode newNode = new TaskNode(name, priority, status);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;

        System.out.println("Task added to Queue");
    }

    void dequeue() {

        if (front == null) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Processing Task: " + front.taskName);

        front = front.next;

        if (front == null)
            rear = null;
    }
}


// HASH TABLE IMPLEMENTATION
class HashTable {

    int SIZE = 10;

    TaskNode table[] = new TaskNode[SIZE];

    int hashFunction(String key) {

        int sum = 0;

        for (int i = 0; i < key.length(); i++)
            sum += key.charAt(i);

        return sum % SIZE;
    }

    void insert(String name, int priority, String status) {

        int index = hashFunction(name);

        TaskNode newNode = new TaskNode(name, priority, status);

        if (table[index] == null)
            table[index] = newNode;

        else {

            TaskNode temp = table[index];

            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }

        System.out.println("Task stored in Hash Table");
    }

    void search(String name) {

        int index = hashFunction(name);

        TaskNode temp = table[index];

        while (temp != null) {

            if (temp.taskName.equalsIgnoreCase(name)) {

                System.out.println("Task Found in Hash Table");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Task not found in Hash Table");
    }
}


// LINKED LIST IMPLEMENTATION
class TaskLinkedList {

    TaskNode head;

    void addTask(String name, int priority, String status) {

        TaskNode newNode = new TaskNode(name, priority, status);

        if (head == null) {
            head = newNode;
            return;
        }

        TaskNode temp = head;

        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;

        System.out.println("Task Added");
    }


    void displayTasks() {

        TaskNode temp = head;

        if (temp == null) {
            System.out.println("No Tasks Available");
            return;
        }

        while (temp != null) {

            System.out.println(
                    "Task: " + temp.taskName +
                    " | Priority: " + temp.priority +
                    " | Status: " + temp.status
            );

            temp = temp.next;
        }
    }


    // LINEAR SEARCH
    void searchTask(String name) {

        TaskNode temp = head;

        while (temp != null) {

            if (temp.taskName.equalsIgnoreCase(name)) {

                System.out.println("Task Found");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Task Not Found");
    }


    // BUBBLE SORT
    void bubbleSort() {

        boolean swapped;
        TaskNode current;

        do {

            swapped = false;
            current = head;

            while (current.next != null) {

                if (current.priority > current.next.priority) {

                    int temp = current.priority;
                    current.priority = current.next.priority;
                    current.next.priority = temp;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);

        System.out.println("Sorted using Bubble Sort");
    }


    // INSERTION SORT
    void insertionSort() {

        if (head == null)
            return;

        TaskNode sorted = null;
        TaskNode current = head;

        while (current != null) {

            TaskNode next = current.next;

            sorted = insertSorted(sorted, current);

            current = next;
        }

        head = sorted;

        System.out.println("Sorted using Insertion Sort");
    }

    TaskNode insertSorted(TaskNode sorted, TaskNode newNode) {

        if (sorted == null || sorted.priority >= newNode.priority) {

            newNode.next = sorted;
            sorted = newNode;
        }

        else {

            TaskNode current = sorted;

            while (current.next != null &&
                    current.next.priority < newNode.priority)
                current = current.next;

            newNode.next = current.next;
            current.next = newNode;
        }

        return sorted;
    }


    // SELECTION SORT
    void selectionSort() {

        TaskNode temp = head;

        while (temp != null) {

            TaskNode min = temp;
            TaskNode r = temp.next;

            while (r != null) {

                if (r.priority < min.priority)
                    min = r;

                r = r.next;
            }

            int x = temp.priority;
            temp.priority = min.priority;
            min.priority = x;

            temp = temp.next;
        }

        System.out.println("Sorted using Selection Sort");
    }
}


// MAIN CLASS
public class DisasterRecoveryOptimizer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskLinkedList list = new TaskLinkedList();
        TaskStack stack = new TaskStack();
        TaskQueue queue = new TaskQueue();
        HashTable hash = new HashTable();

        int choice;

        do {

            System.out.println("\n---- Disaster Recovery System ----");
            System.out.println("1 Add Task");
            System.out.println("2 Display Tasks");
            System.out.println("3 Search Task (Linear)");
            System.out.println("4 Search Task (Hashing)");
            System.out.println("5 Bubble Sort");
            System.out.println("6 Insertion Sort");
            System.out.println("7 Selection Sort");
            System.out.println("8 Push Stack");
            System.out.println("9 Pop Stack");
            System.out.println("10 Enqueue Queue");
            System.out.println("11 Dequeue Queue");
            System.out.println("12 Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Priority: ");
                    int p = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Status: ");
                    String s = sc.nextLine();

                    list.addTask(name, p, s);
                    hash.insert(name, p, s);

                    break;

                case 2:
                    list.displayTasks();
                    break;

                case 3:

                    System.out.print("Enter task name: ");
                    String search = sc.nextLine();

                    list.searchTask(search);
                    break;

                case 4:

                    System.out.print("Enter task name: ");
                    String hashSearch = sc.nextLine();

                    hash.search(hashSearch);
                    break;

                case 5:
                    list.bubbleSort();
                    break;

                case 6:
                    list.insertionSort();
                    break;

                case 7:
                    list.selectionSort();
                    break;

                case 8:

                    System.out.print("Enter task name: ");
                    String st = sc.nextLine();

                    stack.push(st,1,"StackTask");
                    break;

                case 9:
                    stack.pop();
                    break;

                case 10:

                    System.out.print("Enter task name: ");
                    String qt = sc.nextLine();

                    queue.enqueue(qt,1,"QueueTask");
                    break;

                case 11:
                    queue.dequeue();
                    break;

            }

        } while (choice != 12);

        sc.close();
    }
}
